package com.be.dtn_2508_product_service.service.impl;

import com.be.dtn_2508_product_service.dto.request.*;
import com.be.dtn_2508_product_service.entity.Product;
import com.be.dtn_2508_product_service.exception.ApplicationException;
import com.be.dtn_2508_product_service.mapper.ProductMapper;
import com.be.dtn_2508_product_service.repository.ProductRepository;
import com.be.dtn_2508_product_service.service.ProductService;
import jakarta.persistence.criteria.Predicate;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final RedissonClient redissonClient;

    @Override
    public Product create(CreateProductDto createProductDto) {
        // validate
        if (productRepository.existsByName(createProductDto.getName())) {
            throw new RuntimeException("Product name already exists");
        }

        Product creatingProduct = productMapper.fromCreate(createProductDto);
        creatingProduct.setIsDeleted(false);
        return productRepository.save(creatingProduct);
    }

    @Override
    @Cacheable(value = "product_detail", key ="#id", cacheManager = "redisCacheManager")
//    @Cacheable(value = "product_detail", key ="#id", cacheManager = "productDetailCacheManager")
    public Product getById(@NotNull String id) {
        try {
            log.info("Demo calculate so slow");
            Thread.sleep(2000);
        } catch (InterruptedException e){
            throw new RuntimeException(e);
        }

        return productRepository.findById(id)
                .orElseThrow(() -> new ApplicationException("Product not found with id: " + id));
    }

    @Override
    public Product deleteById(String id) {

        Product deletedProduct = getById(id);
        deletedProduct.setIsDeleted(true);
        productRepository.save(deletedProduct);
        return deletedProduct;
    }

    @Override
    public Page<Product> filter(ProductFilterDto productFilterDto, Pageable pageable) {
        Specification<Product> spec = buildFilter(productFilterDto);

        return productRepository.findAll(spec,pageable);
    }

    @Override
    @CacheEvict(
            value = "product_detail",
            key = "#id",
            cacheManager = "redisCacheManager"
    )
    public Product update(String id, UpdateProductDto updateProductDto) {
        if(!productRepository.existsById(id)){
            throw new ApplicationException("Product" + id + "not exist with id: ");
        }
        Product product = productMapper.fromUpdate(updateProductDto);
        product.setId(id);
        productRepository.save(product);
        return product;
    }

    @Override
    public List<Product> search(ProductFilter productFilter) {
        return productRepository.findByIdIn(productFilter.getIds());
    }

    @Override
    @Transactional
    public Boolean lock(LockProductRequest lockProductRequest) {
        List<String> productIds = new ArrayList<>();
        Map<String, Integer> listProductLockQuatity = new HashMap<>();

        for(LockProductItem item : lockProductRequest.getLockProductItems()){
            productIds.add(item.getProductId());
            listProductLockQuatity.put(item.getProductId(), item.getQuantity());
        }


        Collections.sort(productIds);
        String lockKey = "lock:products:" + String.join(",", productIds);

        RLock lock = redissonClient.getLock(lockKey);
//        boolean isLocked = false;

        try{
            if (lock.tryLock(10, 30, TimeUnit.SECONDS)) {
                log.info("Start lock products : {}", productIds);

//                if (!isLocked) {
//                    return false;
//                }

                List<Product> products = productRepository.findByIdIn(productIds);


                for (Product product : products) {
                    if (product == null) {
                        throw new ApplicationException("Some product not found");
                    }
                    int quality = listProductLockQuatity.get(product.getId());
                    int newStock = product.getStock() - quality;

                    if (newStock < 0) {
                        throw new ApplicationException("Invalid new stock");
                    }
                    product.setStock(newStock);
                }

                productRepository.saveAll(products);

            }
        } catch (Exception ex){
            log.error("Lock product error {}", ex.getMessage());
        } finally {
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
            }
        }
        return true;
    }

//    public Specification<Product> hasIds(List<String> ids) {
//        return (root, query, cb) -> {
//            if (ids == null || ids.isEmpty()) {
//                return null;
//            }
//            return root.get("id").in(ids);
//        };
//    }

    public Specification<Product> buildFilter(ProductFilterDto req) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (req.getName() != null) {
                predicates.add(cb.like(root.get("name"), "%" + req.getName() + "%"));
            }

            if (req.getCategoryId() != null) {
                predicates.add(cb.equal(root.get("categoryId"), req.getCategoryId()));
            }

            if (req.getMinPrice() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), req.getMinPrice()));
            }

            if (req.getMaxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), req.getMaxPrice()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}

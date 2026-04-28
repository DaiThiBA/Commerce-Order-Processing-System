package com.be.dtn_2508_product_service.service;

import com.be.dtn_2508_product_service.dto.request.*;
import com.be.dtn_2508_product_service.entity.Product;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    Product create(CreateProductDto createProductDto);
    Product getById(@NotNull String id);
    Product deleteById(String id);

    Page<Product> filter(ProductFilterDto productFilterDto, Pageable pageable);

    Product update(String id, UpdateProductDto updateProductDto);

    List<Product> search(ProductFilter productFilter);

    Boolean lock(LockProductRequest lockProductRequest);
}

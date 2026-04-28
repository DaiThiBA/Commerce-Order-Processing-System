package com.be.dtn_2508_product_service.service.impl;

import com.be.dtn_2508_product_service.dto.request.CategoryFilterDto;
import com.be.dtn_2508_product_service.dto.request.CreateCategoryDto;
import com.be.dtn_2508_product_service.dto.request.UpdateCategoryDto;
import com.be.dtn_2508_product_service.entity.Category;
import com.be.dtn_2508_product_service.exception.ApplicationException;
import com.be.dtn_2508_product_service.mapper.CategoryMapper;
import com.be.dtn_2508_product_service.repository.CategoryRepository;
import com.be.dtn_2508_product_service.service.CategoryService;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public Category create(CreateCategoryDto createCategoryDto) {

        if (categoryRepository.existsByName(createCategoryDto.getName())) {
            throw new ApplicationException("Category name already exists");
        }
        Category createdCategory = categoryMapper.fromCreate(createCategoryDto);
        createdCategory.setIsDeleted(false);
        return categoryRepository.save(createdCategory);
    }

    @Override
    public Category update(String id, UpdateCategoryDto updateCategoryDto) {
        if(!categoryRepository.existsById(id)){
            throw new ApplicationException("Category id: " + id + "not exist");
        }

        Category category = categoryMapper.fromUpdate(updateCategoryDto);
        category.setId(id);

        return categoryRepository.save(category);
    }

    @Override
    public Category getById(String id) {
        return categoryRepository.findById(id).orElseThrow(
                        () -> new ApplicationException("Category id: " + id + "not exist"));
    }

    @Override
    public Category deleteById(String id) {
        Category category = getById(id);
        category.setIsDeleted(true);
        categoryRepository.save(category);

        return category;
    }

    @Override
    public Page<Category> filter(CategoryFilterDto categoryFilterDto, Pageable pageable) {
        Specification<Category> spec = buildFilter(categoryFilterDto);
        return categoryRepository.findAll(spec,pageable);
    }

    public Specification<Category> buildFilter(CategoryFilterDto req) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (req.getName() != null) {
                predicates.add(cb.like(root.get("name"), "%" + req.getName() + "%"));
            }

            if (req.getParentId() != null) {
                predicates.add(cb.equal(root.get("parentId"), req.getParentId()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }




}

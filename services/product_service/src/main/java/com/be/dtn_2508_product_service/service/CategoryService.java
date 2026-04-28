package com.be.dtn_2508_product_service.service;

import com.be.dtn_2508_product_service.dto.request.*;
import com.be.dtn_2508_product_service.entity.Category;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Category create(CreateCategoryDto createCategoryDto);
    Category getById(@NotNull String id);
    Category deleteById(String id);

    Page<Category> filter(CategoryFilterDto categoryFilterDto, Pageable pageable);

    Category update(String id, UpdateCategoryDto updateCategoryDto);
}

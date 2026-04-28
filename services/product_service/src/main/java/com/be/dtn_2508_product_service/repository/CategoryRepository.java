package com.be.dtn_2508_product_service.repository;

import com.be.dtn_2508_product_service.entity.Category;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CategoryRepository extends
        JpaRepository<Category, String>,
        JpaSpecificationExecutor<Category> {
    boolean existsByName(@NotEmpty String name);
}

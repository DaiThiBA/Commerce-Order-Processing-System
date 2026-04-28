package com.be.dtn_2508_product_service.mapper;

import com.be.dtn_2508_product_service.dto.request.CreateCategoryDto;
import com.be.dtn_2508_product_service.dto.request.UpdateCategoryDto;
import com.be.dtn_2508_product_service.entity.Category;
import com.be.dtn_2508_product_service.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category fromCreate(CreateCategoryDto createCategoryDto);
    Category fromUpdate(UpdateCategoryDto updateCategoryDto);
}


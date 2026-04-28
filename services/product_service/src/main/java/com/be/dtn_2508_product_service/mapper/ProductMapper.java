package com.be.dtn_2508_product_service.mapper;

import com.be.dtn_2508_product_service.dto.request.CreateProductDto;
import com.be.dtn_2508_product_service.dto.request.UpdateProductDto;
import com.be.dtn_2508_product_service.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product fromCreate(CreateProductDto createProductDto);
    Product fromUpdate(UpdateProductDto updateProductDto);
}

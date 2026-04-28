package com.be.dtn_2508_product_service.controller;

import com.be.dtn_2508_product_service.common.BaseResponse;
import com.be.dtn_2508_product_service.dto.request.*;
import com.be.dtn_2508_product_service.entity.Product;
import com.be.dtn_2508_product_service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<BaseResponse<Product>> create(@Valid @RequestBody CreateProductDto createProductDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(productService.create(createProductDto), "Create product successful"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Product>> getById(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(productService.getById(id), "Get product by id successful"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Product>> update(
            @PathVariable String id,
            @RequestBody UpdateProductDto updateProductDto
            ){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(productService.update(id, updateProductDto), "Update product by id successful"));
    }

    @PutMapping("/lock")
    public ResponseEntity<BaseResponse<Boolean>> lock(
            @RequestBody LockProductRequest lockProductRequest){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(productService.lock(lockProductRequest), "lock product successful"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Product>> deleteById(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>( productService.deleteById(id), "delete by id successful"));
    }


    @GetMapping("/filter")
    public ResponseEntity<BaseResponse<Page<Product>>> filter(
            @ModelAttribute ProductFilterDto request,
            Pageable pageable
    ) {
        Page<Product> page = productService.filter(request, pageable);
        return ResponseEntity.ok(new BaseResponse<>(page, "success"));
    }

    @PostMapping("/search")
    public ResponseEntity<BaseResponse<List<Product>>> search(@RequestBody ProductFilter productFilter){
        return ResponseEntity.ok(new BaseResponse<>(productService.search(productFilter),"search product success"));
    }



}
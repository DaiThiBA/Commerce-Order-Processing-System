package com.be.dtn_2508_product_service.controller;

import com.be.dtn_2508_product_service.common.BaseResponse;
import com.be.dtn_2508_product_service.dto.request.*;
import com.be.dtn_2508_product_service.entity.Category;
import com.be.dtn_2508_product_service.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<BaseResponse<Category>> create(@Valid @RequestBody CreateCategoryDto createCategoryDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(categoryService.create(createCategoryDto), "Create category successful"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Category>> getById(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(categoryService.getById(id), "Get category by id successful"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Category>> update(
            @PathVariable String id,
            @RequestBody UpdateCategoryDto updateCategoryDto
            ){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(categoryService.update(id, updateCategoryDto), "Update category by id successful"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Category>> deleteById(@PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>( categoryService.deleteById(id), "delete by id successful"));
    }


    @GetMapping("/filter")
    public ResponseEntity<BaseResponse<Page<Category>>> filter(
            @ModelAttribute CategoryFilterDto request,
            Pageable pageable
    ) {
        Page<Category> page = categoryService.filter(request, pageable);
        return ResponseEntity.ok(new BaseResponse<>(page, "success"));
    }

}

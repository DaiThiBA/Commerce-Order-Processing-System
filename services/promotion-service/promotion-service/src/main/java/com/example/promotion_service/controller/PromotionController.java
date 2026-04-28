package com.example.promotion_service.controller;

import com.example.promotion_service.common.BaseResponse;
import com.example.promotion_service.entity.Promotion;
import com.example.promotion_service.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/promotions")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    @GetMapping("/{code}")
    public ResponseEntity<BaseResponse<Promotion>> getByCode(@PathVariable String code){
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(promotionService.getByCode(code), "Get category by id successful"));
    }
}

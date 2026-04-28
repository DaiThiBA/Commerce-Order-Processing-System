package com.example.promotion_service.service;

import com.example.promotion_service.entity.Promotion;

public interface PromotionService {
    Promotion getByCode(String code);
    Boolean lock(String code);
}

package com.example.promotion_service.service.impl;

import com.example.promotion_service.entity.Promotion;
import com.example.promotion_service.exception.ApplicationException;
import com.example.promotion_service.repository.PromotionRepository;
import com.example.promotion_service.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;

    @Override
    public Promotion getByCode(String code) {
        Promotion promotion = promotionRepository.findByCode(code);

        if(promotion == null){
            throw new ApplicationException("Promotion is not found");
        }

        //Hiện tại sau Ngày hết hạn
        if(Instant.now().isAfter(promotion.getEndDate())){
            throw new ApplicationException("Promotion is expired");
        }

        //Hiện tại trước ngày bắt đâù
        if(Instant.now().isBefore(promotion.getStartDate())){
            throw new ApplicationException("Promotion is not start");
        }

        if(promotion.getUsageLimit() <= 0 ){
            throw new ApplicationException("Promotion is not available");
        }
        return promotion;
    }

    @Override
    public Boolean lock(String code) {
        Promotion promotion = promotionRepository.findByCode(code);

        if(promotion == null){
            throw new ApplicationException("Promotion is not found");
        }

        // Logic chỉ sử dụng 1 promotion khi dùng
        int newUsageLimit = promotion.getUsageLimit() - 1;

        if(newUsageLimit < 0){
            throw new ApplicationException("Promotion is not available");
        }
        promotion.setUsageLimit(newUsageLimit);

        promotionRepository.save(promotion);
        return true;
    }
}

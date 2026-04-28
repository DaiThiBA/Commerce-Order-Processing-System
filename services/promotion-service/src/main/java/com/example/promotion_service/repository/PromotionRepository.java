package com.example.promotion_service.repository;

import com.example.promotion_service.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion,String> {
    Promotion findByCode(String code);
}

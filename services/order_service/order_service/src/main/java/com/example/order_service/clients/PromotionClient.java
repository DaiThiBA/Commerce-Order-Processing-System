package com.example.order_service.clients;

import com.example.order_service.clients.dto.response.PromotionRes;

public interface PromotionClient {
    PromotionRes getByCode(String code);
}

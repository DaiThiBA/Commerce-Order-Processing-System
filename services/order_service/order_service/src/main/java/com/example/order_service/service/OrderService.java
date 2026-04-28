package com.example.order_service.service;

import com.example.order_service.consumer.dto.OrderChangedStatusEvent;
import com.example.order_service.dto.request.CreateOrderRequest;
import com.example.order_service.dto.response.OrderResponse;

public interface OrderService {

    OrderResponse create(CreateOrderRequest request, String promotionCode);

    public OrderResponse updateStatus(OrderChangedStatusEvent orderChangedStatusEvent);
}

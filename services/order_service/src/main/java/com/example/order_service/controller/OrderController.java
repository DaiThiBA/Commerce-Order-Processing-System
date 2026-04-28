package com.example.order_service.controller;

import com.example.order_service.dto.request.CreateOrderRequest;
import com.example.order_service.dto.response.OrderResponse;
import com.example.order_service.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/{promotionCode}")
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest request, @PathVariable String promotionCode){
        return ResponseEntity.ok(orderService.create(request, promotionCode));
    }

}

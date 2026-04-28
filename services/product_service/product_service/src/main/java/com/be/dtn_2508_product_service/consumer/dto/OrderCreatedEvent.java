package com.be.dtn_2508_product_service.consumer.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class OrderCreatedEvent extends Order {
    private List<OrderItem> orderItems;
    private String promotionCode;
}

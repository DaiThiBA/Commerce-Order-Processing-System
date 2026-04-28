package com.example.order_service.event;

import com.example.order_service.entity.Order;
import com.example.order_service.entity.OrderItem;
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

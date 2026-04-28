package com.example.order_service.consumer.dto;

import com.example.order_service.entity.BaseEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class OrderChangedStatusEvent extends BaseEntity {
    private String orderId;
    private String status;
    private String previousStatus;
}

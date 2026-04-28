package com.be.dtn_2508_product_service.event;

import com.be.dtn_2508_product_service.entity.BaseEntity;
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

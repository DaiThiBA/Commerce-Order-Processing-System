package com.example.order_service.dto.response;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse   {
    private String id;
    private String customerId;
    private Integer totalAmount;
    @NotNull
    private Instant createdDate;
    @NotNull
    private String createdBy;
    private String lastModifiedDate;
    private String lastModifiedBy;
    private Boolean isDeleted;
}

package com.example.order_service.clients.dto.response;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
public class PromotionRes {

    private String name;

    private String code;

    private String discountType;

    private Integer discountValue;

    private Integer minOrderValue;

    private Instant startDate;

    private Instant endDate;

    private Integer usageLimit;
}


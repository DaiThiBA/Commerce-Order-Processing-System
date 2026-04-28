package com.example.order_service.clients.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class GetPromotionDTO {
    @NotNull
    private String code;
}

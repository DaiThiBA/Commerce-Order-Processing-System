package com.example.order_service.clients.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Setter
@Getter
public class ProductFilter {
    private List<String> ids;
}

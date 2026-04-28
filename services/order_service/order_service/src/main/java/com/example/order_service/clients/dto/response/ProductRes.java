package com.example.order_service.clients.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRes {
    private String id;

    private String name;

    private Integer price;

    private Integer stock;

    private String categoryId;
}

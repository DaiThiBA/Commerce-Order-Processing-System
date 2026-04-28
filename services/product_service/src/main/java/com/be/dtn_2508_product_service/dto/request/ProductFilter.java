package com.be.dtn_2508_product_service.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductFilter {

    private String id;

    private List<String> ids;

    private String name;

    private Integer price;

    private Integer stock;

    private String categoryId;
}

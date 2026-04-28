package com.be.dtn_2508_product_service.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProductDto {
    @NotEmpty
    private String name;
    @NotNull
    @Positive
    private Integer price;
    @NotNull
    @Positive
    private Integer stock;

    @NotEmpty
    private String categoryId;
}

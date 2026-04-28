package com.be.dtn_2508_product_service.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateProductDto {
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

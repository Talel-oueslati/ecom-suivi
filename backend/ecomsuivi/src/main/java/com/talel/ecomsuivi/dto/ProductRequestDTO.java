package com.talel.ecomsuivi.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductRequestDTO {

    @NotNull
    private String name;

    private String description;

    @NotNull @Positive
    private Double price;

    @NotNull
    private Integer stock;

    @NotNull
    private Long brandId;


}

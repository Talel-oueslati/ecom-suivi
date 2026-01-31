package com.talel.ecomsuivi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BrandRequestDTO {
    @NotBlank
    private String name;
}

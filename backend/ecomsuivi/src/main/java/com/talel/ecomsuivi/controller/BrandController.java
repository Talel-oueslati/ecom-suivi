package com.talel.ecomsuivi.controller;

import com.talel.ecomsuivi.dto.BrandRequestDTO;
import com.talel.ecomsuivi.dto.BrandResponseDTO;
import com.talel.ecomsuivi.service.BrandService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping
    public BrandResponseDTO create(@Valid @RequestBody BrandRequestDTO dto) {
        return brandService.create(dto);
    }

    @GetMapping
    public List<BrandResponseDTO> getAll() {
        return brandService.getAll();
    }
}

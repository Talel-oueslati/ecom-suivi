package com.talel.ecomsuivi.controller;

import com.talel.ecomsuivi.dto.ProductRequestDTO;
import com.talel.ecomsuivi.dto.ProductResponseDTO;
import com.talel.ecomsuivi.service.ProductService;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponseDTO> getAll() {
        return productService.getAll();
    }

    @PostMapping
    public ProductResponseDTO create(@Valid @RequestBody ProductRequestDTO dto) {
        return productService.create(dto);
    }
    @GetMapping("/paged")
public Page<ProductResponseDTO> getPaged(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy
) {
    return productService.getAllPaged(page, size, sortBy);
}
}

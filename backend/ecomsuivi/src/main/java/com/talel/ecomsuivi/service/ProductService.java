package com.talel.ecomsuivi.service;
import org.springframework.data.domain.Page;


import com.talel.ecomsuivi.dto.ProductRequestDTO;
import com.talel.ecomsuivi.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO create(ProductRequestDTO dto);
    List<ProductResponseDTO> getAll();
    Page<ProductResponseDTO> getAllPaged(int page, int size, String sortBy);
}


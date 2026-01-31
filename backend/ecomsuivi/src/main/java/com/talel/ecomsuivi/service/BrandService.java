package com.talel.ecomsuivi.service;

import com.talel.ecomsuivi.dto.BrandRequestDTO;
import com.talel.ecomsuivi.dto.BrandResponseDTO;

import java.util.List;

public interface BrandService {
    BrandResponseDTO create(BrandRequestDTO dto);
    List<BrandResponseDTO> getAll();
}

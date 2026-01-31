package com.talel.ecomsuivi.service.impl;

import com.talel.ecomsuivi.dto.BrandRequestDTO;
import com.talel.ecomsuivi.dto.BrandResponseDTO;
import com.talel.ecomsuivi.entity.Brand;
import com.talel.ecomsuivi.repository.BrandRepository;
import com.talel.ecomsuivi.service.BrandService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    public BrandServiceImpl(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Override
    public BrandResponseDTO create(BrandRequestDTO dto) {
        Brand brand = new Brand();
        brand.setName(dto.getName());
        Brand saved = brandRepository.save(brand);

        BrandResponseDTO response = new BrandResponseDTO();
        response.setId(saved.getId());
        response.setName(saved.getName());
        return response;
    }

    @Override
    public List<BrandResponseDTO> getAll() {
        return brandRepository.findAll()
                .stream()
                .map(b -> {
                    BrandResponseDTO dto = new BrandResponseDTO();
                    dto.setId(b.getId());
                    dto.setName(b.getName());
                    return dto;
                })
                .toList();
    }
}

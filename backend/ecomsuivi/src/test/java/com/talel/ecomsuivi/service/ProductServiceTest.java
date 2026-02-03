package com.talel.ecomsuivi.service;

import com.talel.ecomsuivi.dto.BrandRequestDTO;
import com.talel.ecomsuivi.entity.Brand;
import com.talel.ecomsuivi.repository.BrandRepository;
import com.talel.ecomsuivi.service.impl.BrandServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BrandServiceTest {

    private BrandRepository brandRepository;
    private BrandService brandService;

    @BeforeEach
    void setUp() {
        brandRepository = mock(BrandRepository.class);
        brandService = new BrandServiceImpl(brandRepository);
    }

    @Test
    void testCreateBrand() {
        BrandRequestDTO dto = new BrandRequestDTO();
        dto.setName("Nike");

        Brand savedBrand = new Brand();
        savedBrand.setId(1L);
        savedBrand.setName("Nike");

        when(brandRepository.save(any(Brand.class))).thenReturn(savedBrand);

        var result = brandService.create(dto);
        assertEquals("Nike", result.getName());
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllBrands() {
        Brand b1 = new Brand();
        b1.setId(1L); b1.setName("Nike");
        Brand b2 = new Brand();
        b2.setId(2L); b2.setName("Adidas");

        when(brandRepository.findAll()).thenReturn(List.of(b1, b2));

        var brands = brandService.getAll();
        assertEquals(2, brands.size());
    }
}

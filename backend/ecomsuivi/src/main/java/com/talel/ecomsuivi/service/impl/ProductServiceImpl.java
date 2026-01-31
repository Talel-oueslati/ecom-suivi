package com.talel.ecomsuivi.service.impl;

import com.talel.ecomsuivi.dto.ProductRequestDTO;
import com.talel.ecomsuivi.dto.ProductResponseDTO;
import com.talel.ecomsuivi.entity.Brand;
import com.talel.ecomsuivi.entity.Product;
import com.talel.ecomsuivi.repository.BrandRepository;
import com.talel.ecomsuivi.repository.ProductRepository;
import com.talel.ecomsuivi.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;

    public ProductServiceImpl(ProductRepository productRepository,
            BrandRepository brandRepository) {
        this.productRepository = productRepository;
        this.brandRepository = brandRepository;
    }

    @Override
    public Page<ProductResponseDTO> getAllPaged(int page, int size, String sortBy) {
        PageRequest pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        return productRepository.findAll(pageable)
                .map(this::toResponse);
    }

    @Override
    public ProductResponseDTO create(ProductRequestDTO dto) {
        Brand brand = brandRepository.findById(dto.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setBrand(brand);

        Product saved = productRepository.save(product);
        return toResponse(saved);
    }

    @Override
    public List<ProductResponseDTO> getAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ProductResponseDTO toResponse(Product p) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setDescription(p.getDescription());
        dto.setPrice(p.getPrice());
        dto.setStock(p.getStock());
        dto.setBrandName(p.getBrand().getName());
        return dto;
    }
}

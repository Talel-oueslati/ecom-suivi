package com.talel.ecomsuivi.repository;

import com.talel.ecomsuivi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findAll(org.springframework.data.domain.Pageable pageable);
}

package com.pet.warehousems.repository;

import com.pet.warehousems.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // auto save(), findById(), findAll(), deleteById()
    Optional<Product> findByTitle(String title);
}

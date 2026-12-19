package com.jgabriel.padaria_api.repositories;

import com.jgabriel.padaria_api.entites.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

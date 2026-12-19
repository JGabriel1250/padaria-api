package com.jgabriel.padaria_api.service;

import com.jgabriel.padaria_api.entites.Product;
import com.jgabriel.padaria_api.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        Optional<Product> obj = repository.findById(id);
        return obj.orElseThrow(() -> new IllegalArgumentException("Product not found. Id: " + id));
    }
}

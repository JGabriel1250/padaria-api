package com.jgabriel.padaria_api.repositories;

import com.jgabriel.padaria_api.entites.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

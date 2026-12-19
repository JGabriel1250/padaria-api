package com.jgabriel.padaria_api.repositories;

import com.jgabriel.padaria_api.entites.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}

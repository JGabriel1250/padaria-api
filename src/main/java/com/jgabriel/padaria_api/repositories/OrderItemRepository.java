package com.jgabriel.padaria_api.repositories;

import com.jgabriel.padaria_api.entites.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}

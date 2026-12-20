package com.jgabriel.padaria_api.config;

import com.jgabriel.padaria_api.entites.Category;
import com.jgabriel.padaria_api.entites.Order;
import com.jgabriel.padaria_api.entites.OrderItem;
import com.jgabriel.padaria_api.entites.Product;
import com.jgabriel.padaria_api.entites.enums.OrderStatus;
import com.jgabriel.padaria_api.repositories.CategoryRepository;
import com.jgabriel.padaria_api.repositories.OrderItemRepository;
import com.jgabriel.padaria_api.repositories.OrderRepository;
import com.jgabriel.padaria_api.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.Instant;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public void run(String... args) throws Exception {

        Category cat1 = new Category(null, "Pães");
        Category cat2 = new Category(null, "Bolos e Tortas");
        Category cat3 = new Category(null, "Bebidas");

        Product p1 = new Product(null, "Pão Francês", 0.75, 100, cat1);
        Product p2 = new Product(null, "Pão de Queijo", 2.50, 50, cat1);
        Product p3 = new Product(null, "Bolo de Cenoura", 25.00, 10, cat2);
        Product p4 = new Product(null, "Café Expresso", 5.00, 40, cat3);

        categoryRepository.saveAll(Arrays.asList(cat1, cat2, cat3));
        productRepository.saveAll(Arrays.asList(p1, p2, p3, p4));

        Order o1 = new Order(null, Instant.parse("2026-12-20T12:00:00Z"), OrderStatus.READY);
        Order o2 = new Order(null, Instant.parse("2026-12-20T12:15:00Z"), OrderStatus.PREPARING);

        orderRepository.saveAll(Arrays.asList(o1, o2));

        OrderItem oi1 = new OrderItem(o1, p1, 10, p1.getPrice());
        OrderItem oi2 = new OrderItem(o1, p4, 2, p4.getPrice());
        OrderItem oi3 = new OrderItem(o2, p3, 1, p3.getPrice());
        OrderItem oi4 = new OrderItem(o2, p2, 4, p2.getPrice());

        orderItemRepository.saveAll(Arrays.asList(oi1, oi2, oi3, oi4));
    }

}

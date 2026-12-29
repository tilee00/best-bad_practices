package com.example.aop.repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.example.aop.dto.record.Order;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {
    private final Map<Long, Order> store = new ConcurrentHashMap<>();

    public ProductRepository() {
        store.put(1L, new Order(1L, "Mei", 45.00));
        store.put(2L, new Order(2L, "Tariq", 120.50));
    }

    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Order save(Order order) {
        store.put(order.id(), order);
        return order;
    }
}

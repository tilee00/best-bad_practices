package com.example.aop.service.impl;

import com.example.aop.dto.ApiResponse;
import com.example.aop.repository.ProductRepository;
import com.example.aop.dto.record.Order;
import com.example.aop.service.IProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@RequiredArgsConstructor
@Service
public class ProductSvc implements IProductService {

    private final ProductRepository repository;

    public ApiResponse<Order> checkout(Long orderId) {
        Order order = repository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
        return ApiResponse.setSuccess(repository.save(new Order(order.id(), order.customer(), order.amount() * 1.06)));
    }

}





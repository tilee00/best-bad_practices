package com.example.aop.service;

import com.example.aop.dto.ApiResponse;
import com.example.aop.dto.record.Order;

public interface IProductService {

    ApiResponse<Order> checkout(Long orderId);

}


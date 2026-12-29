package com.example.aop.web.rest;

import com.example.aop.dto.ApiResponse;
import com.example.aop.dto.record.Order;
import com.example.aop.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService iService;

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> create() {
        return iService.checkout(1L).toResponseEntity();
    }

}

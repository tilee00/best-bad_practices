package com.example.aop.service.impl;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.example.aop.dto.record.PaymentReceipt;
import com.example.aop.service.PaymentProcessor;
import org.springframework.stereotype.Service;

@Service("stripe")
public class StripePaymentProcessor implements PaymentProcessor {

    @Override
    public String providerName() {
        return "STRIPE";
    }

    @Override
    public PaymentReceipt charge(String orderId, BigDecimal amount) {
        return new PaymentReceipt(
            "ch_" + UUID.randomUUID().toString().substring(0, 8),
            providerName(),
            amount,
            "PAID",
            Instant.now()
        );
    }
    // Uses PaymentProcessor.refund(...) by default
}
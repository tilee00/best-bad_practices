package com.example.aop.service.impl;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.example.aop.dto.record.PaymentReceipt;
import com.example.aop.service.PaymentProcessor;
import org.springframework.stereotype.Service;

@Service("paypal")
public class PayPalPaymentProcessor implements PaymentProcessor {

    @Override
    public String providerName() {
        return "PAYPAL";
    }

    @Override
    public PaymentReceipt charge(String orderId, BigDecimal amount) {
        return new PaymentReceipt(
            "PAY-" + UUID.randomUUID().toString().substring(0, 8),
            providerName(),
            amount,
            "COMPLETED",
            Instant.now()
        );
    }

    // Overrides the default method with custom behavior
    @Override
    public PaymentReceipt refund(String transactionId, BigDecimal amount) {
        return new PaymentReceipt(
            transactionId,
            providerName(),
            amount.negate(),
            "REFUNDED_INSTANT",
            Instant.now()
        );
    }
}
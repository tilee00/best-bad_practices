package com.example.aop.service;

import com.example.aop.dto.record.PaymentReceipt;

import java.math.BigDecimal;
import java.time.Instant;

public interface PaymentProcessor {

    String providerName();

    PaymentReceipt charge(String orderId, BigDecimal amount);

    // Default method: shared by all implementations unless overridden
    default PaymentReceipt refund(String transactionId, BigDecimal amount) {
        return new PaymentReceipt(
            transactionId,
            providerName(),
            amount.negate(),
            "REFUND_PENDING",
            Instant.now()
        );
    }

    // Default method calling another interface method
    default String summaryLine(PaymentReceipt receipt) {
        return receipt.provider() + " [" + receipt.status() + "] -> " + receipt.amount();
    }
}
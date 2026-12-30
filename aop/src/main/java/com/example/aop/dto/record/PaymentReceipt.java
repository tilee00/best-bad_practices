package com.example.aop.dto.record;

import java.math.BigDecimal;
import java.time.Instant;

public record PaymentReceipt(
    String transactionId,
    String provider,
    BigDecimal amount,
    String status,
    Instant createdAt
) {}
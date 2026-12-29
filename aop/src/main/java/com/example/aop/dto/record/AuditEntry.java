package com.example.aop.dto.record;

import java.time.Instant;

public record AuditEntry(
    String id,
    String entity,
    String recordId,
    String actor,
    Instant occurredAt,
    TaxFiling beforeValue,
    TaxFiling afterValue,
    String status,
    String sha256Proof
) {}
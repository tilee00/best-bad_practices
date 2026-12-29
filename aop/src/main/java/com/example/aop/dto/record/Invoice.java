package com.example.aop.dto.record;

public record Invoice(String id, String ownerId, int amountCents, boolean voided) {}
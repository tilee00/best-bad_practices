package com.example.aop.repository;

import com.example.aop.dto.record.Invoice;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InvoiceRepository {
    private final Map<String, Invoice> store = new ConcurrentHashMap<>();

    InvoiceRepository() {
        store.put("inv-1", new Invoice("inv-1", "user-alice", 5000, false));
        store.put("inv-2", new Invoice("inv-2", "user-bob", 9000, false));
    }

    public Invoice findById(String id) {
        Invoice inv = store.get(id);
        if (inv == null) {
            throw new IllegalArgumentException("Invoice not found: " + id);
        }
        return inv;
    }

    public void save(Invoice invoice) {
        store.put(invoice.id(), invoice);
    }
}
package com.example.aop.service;

import com.example.aop.annotation.RequireInvoiceAccess;
import com.example.aop.dto.record.Invoice;
import com.example.aop.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository repository;

    @RequireInvoiceAccess(adminRole = "ADMIN")
    public Invoice voidInvoice(String invoiceId) {
        Invoice current = repository.findById(invoiceId);
        Invoice updated = new Invoice(current.id(), current.ownerId(), current.amountCents(), true);
        repository.save(updated);
        return updated;
    }
}
package com.example.aop.service;

import com.example.aop.annotation.AuditChange;
import com.example.aop.dto.record.TaxFiling;
import com.example.aop.dto.record.UpdateTaxRequest;
import com.example.aop.repository.TaxFilingRepository;
import org.springframework.stereotype.Service;

@Service
public class TaxFilingService {
    private final TaxFilingRepository repository;

    TaxFilingService(TaxFilingRepository repository) {
        this.repository = repository;
    }

    public TaxFiling getFiling(String id) {
        return repository.findById(id);
    }

    @AuditChange(entity = "TAX_FILING")
    public TaxFiling updateFiling(String id, UpdateTaxRequest req, String actor) {
        TaxFiling current = repository.findById(id);
        TaxFiling updated = new TaxFiling(
            current.id(),
            current.taxpayerId(),
            req.taxAmountCents(),
            req.status()
        );
        repository.save(updated);
        return updated;
    }
}
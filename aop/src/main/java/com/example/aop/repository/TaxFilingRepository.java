package com.example.aop.repository;

import com.example.aop.dto.record.TaxFiling;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TaxFilingRepository {
    private final Map<String, TaxFiling> filings = new ConcurrentHashMap<>();

    TaxFilingRepository() {
        filings.put("TF-100", new TaxFiling("TF-100", "TP-01", 120_000L, "DRAFT"));
    }

    public TaxFiling findById(String id) {
        TaxFiling filing = filings.get(id);
        if (filing == null) {
            throw new IllegalArgumentException("Tax filing not found: " + id);
        }
        return filing;
    }

    public void save(TaxFiling filing) {
        filings.put(filing.id(), filing);
    }
}
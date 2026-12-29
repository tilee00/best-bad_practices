package com.example.aop.web.rest;

import com.example.aop.dto.record.AuditEntry;
import com.example.aop.dto.record.TaxFiling;
import com.example.aop.dto.record.UpdateTaxRequest;
import com.example.aop.repository.AuditLogRepository;
import com.example.aop.service.TaxFilingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tax-filings")
@RequiredArgsConstructor
public class TaxFilingController {
    private final TaxFilingService service;
    private final AuditLogRepository auditLogRepository;

    @GetMapping("/{id}")
    public TaxFiling get(@PathVariable String id) {
        return service.getFiling(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaxFiling> update(
        @PathVariable String id,
        @RequestBody UpdateTaxRequest request,
        @RequestHeader(value = "X-Actor", defaultValue = "anonymous") String actor
    ) {
        return ResponseEntity.ok(service.updateFiling(id, request, actor));
    }

    @GetMapping("/audit-logs")
    public List<AuditEntry> logs() {
        return auditLogRepository.findAll();
    }
}
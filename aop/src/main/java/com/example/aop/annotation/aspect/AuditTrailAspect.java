package com.example.aop.annotation.aspect;

import java.time.Instant;
import java.util.UUID;

import com.example.aop.annotation.AuditChange;
import com.example.aop.dto.record.AuditEntry;
import com.example.aop.dto.record.TaxFiling;
import com.example.aop.dto.record.UpdateTaxRequest;
import com.example.aop.repository.AuditLogRepository;
import com.example.aop.repository.TaxFilingRepository;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditTrailAspect {
    private final TaxFilingRepository filingRepository;
    private final AuditLogRepository auditLogRepository;

    AuditTrailAspect(TaxFilingRepository filingRepository, AuditLogRepository auditLogRepository) {
        this.filingRepository = filingRepository;
        this.auditLogRepository = auditLogRepository;
    }

    @Around("@annotation(auditChange) && args(id, request, actor)")
    public Object recordChange(
        ProceedingJoinPoint pjp,
        AuditChange auditChange,
        String id,
        UpdateTaxRequest request,
        String actor
    ) throws Throwable {
        Instant startedAt = Instant.now();
        TaxFiling before = filingRepository.findById(id);

        try {
            Object result = pjp.proceed();
            TaxFiling after = (result instanceof TaxFiling filing) ? filing : filingRepository.findById(id);
            writeLog(auditChange.entity(), id, actor, startedAt, before, after, "SUCCESS");
            return result;
        } catch (Throwable ex) {
            writeLog(auditChange.entity(), id, actor, startedAt, before, null, "FAILED:" + ex.getClass().getSimpleName());
            throw ex;
        }
    }

    private void writeLog(
        String entity,
        String recordId,
        String actor,
        Instant occurredAt,
        TaxFiling before,
        TaxFiling after,
        String status
    ) {
        String entryId = UUID.randomUUID().toString();
        String payload = entryId + "|" + entity + "|" + recordId + "|" + actor + "|" + occurredAt + "|" + before + "|" + after + "|" + status;
        auditLogRepository.append(new AuditEntry(
            entryId,
            entity,
            recordId,
            actor,
            occurredAt,
            before,
            after,
            status,
            AuditLogRepository.digest(payload)
        ));
    }
}
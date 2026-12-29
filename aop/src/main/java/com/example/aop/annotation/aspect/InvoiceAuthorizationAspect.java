package com.example.aop.annotation.aspect;

import com.example.aop.annotation.RequireInvoiceAccess;
import com.example.aop.config.SecurityContextHolder;
import com.example.aop.dto.record.Invoice;
import com.example.aop.dto.record.UserPrincipal;
import com.example.aop.exception.AccessDeniedException;
import com.example.aop.repository.InvoiceRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
class InvoiceAuthorizationAspect {
    private final InvoiceRepository repository;

    InvoiceAuthorizationAspect(InvoiceRepository repository) {
        this.repository = repository;
    }

    @Before("@annotation(guard) && args(invoiceId,..)")
    public void checkAccess(JoinPoint jp, RequireInvoiceAccess guard, String invoiceId) {
        UserPrincipal principal = SecurityContextHolder.get();
        Invoice invoice = repository.findById(invoiceId);

        boolean isAdmin = principal.hasRole(guard.adminRole());
        boolean isOwner = invoice.ownerId().equals(principal.userId());

        if (!isAdmin && !isOwner) {
            throw new AccessDeniedException(
                "User " + principal.userId() + " cannot access invoice " + invoiceId
            );
        }
    }
}
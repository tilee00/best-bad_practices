package com.example.aop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import com.example.aop.config.SecurityContextHolder;
import com.example.aop.dto.record.Invoice;
import com.example.aop.dto.record.UserPrincipal;
import com.example.aop.exception.AccessDeniedException;
import com.example.aop.repository.InvoiceRepository;
import com.example.aop.service.InvoiceService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class InvoiceAuthorizationAspectTest {

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clear();
    }

    @Test
    void ownerCanVoidOwnInvoice() {
        SecurityContextHolder.set(new UserPrincipal("user-alice", Set.of("USER")));

        Invoice result = invoiceService.voidInvoice("inv-1");

        assertTrue(result.voided());
    }

    @Test
    void adminCanVoidAnyInvoice() {
        SecurityContextHolder.set(new UserPrincipal("user-admin", Set.of("ADMIN")));

        Invoice result = invoiceService.voidInvoice("inv-2");

        assertTrue(result.voided());
    }

    @Test
    void nonOwnerWithoutAdminRoleIsBlockedFailFast() {
        SecurityContextHolder.set(new UserPrincipal("user-alice", Set.of("USER")));

        assertThrows(AccessDeniedException.class, () -> invoiceService.voidInvoice("inv-2"));
        assertEquals(false, invoiceRepository.findById("inv-2").voided());
    }
}
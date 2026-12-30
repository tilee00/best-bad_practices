package com.example.aop.web.rest;

import java.math.BigDecimal;
import java.util.Map;

import com.example.aop.dto.record.PaymentReceipt;
import com.example.aop.service.PaymentProcessor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final Map<String, PaymentProcessor> processors;

    public PaymentController(Map<String, PaymentProcessor> processors) {
        this.processors = processors;
    }

    @PostMapping("/{provider}/charge")
    public Map<String, Object> charge(
            @PathVariable String provider,
            @RequestParam String orderId,
            @RequestParam BigDecimal amount) {

        PaymentProcessor processor = getProcessor(provider);
        PaymentReceipt receipt = processor.charge(orderId, amount);

        return Map.of(
            "summary", processor.summaryLine(receipt),
            "receipt", receipt
        );
    }

    @PostMapping("/{provider}/refund")
    public Map<String, Object> refund(
            @PathVariable String provider,
            @RequestParam String transactionId,
            @RequestParam BigDecimal amount) {

        PaymentProcessor processor = getProcessor(provider);
        PaymentReceipt receipt = processor.refund(transactionId, amount);

        return Map.of(
            "summary", processor.summaryLine(receipt),
            "receipt", receipt
        );
    }

    private PaymentProcessor getProcessor(String provider) {
        PaymentProcessor processor = processors.get(provider.toLowerCase());
        if (processor == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown provider: " + provider);
        }
        return processor;
    }
}
package com.example.aop.service;

import com.example.aop.annotation.SimpleCache;
import org.springframework.stereotype.Service;

@Service
public class ExchangeRateService {

    @SimpleCache
    public double getRate(String fromCurrency, String toCurrency) {
        // Simulate a slow external API call (2 seconds)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return switch (fromCurrency + "->" + toCurrency) {
            case "USD->MYR" -> 4.45;
            case "USD->SGD" -> 1.34;
            default -> 1.0;
        };
    }
}
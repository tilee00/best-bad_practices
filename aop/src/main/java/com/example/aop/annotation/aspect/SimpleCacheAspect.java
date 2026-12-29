package com.example.aop.annotation.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Aspect
@Component
@Slf4j
public class SimpleCacheAspect {

    // Thread-safe map (key-value storage safe for multiple requests at once)
    private final Map<String, Object> cacheMap = new ConcurrentHashMap<>();

    @Around("@annotation(com.example.aop.annotation.SimpleCache)")
    public Object cache(ProceedingJoinPoint pjp) throws Throwable {
        // Include method signature so two different methods with same args don't collide
        String key = pjp.getSignature().toShortString() + Arrays.deepToString(pjp.getArgs());
        log.info("cache key: {}", key); // ExchangeRateService.getRate(..)[USD, MYR]

        if (cacheMap.containsKey(key)) {
            System.out.println("[CACHE HIT] Returning saved result for " + key);
            return cacheMap.get(key); // skips real method
        }

        System.out.println("[CACHE MISS] Running slow method for " + key);
        Object result = pjp.proceed();
        cacheMap.put(key, result);
        return result;
    }
}
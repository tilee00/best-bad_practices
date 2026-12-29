package com.example.aop.annotation.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class SimpleRetryAspect {

    @Around("@annotation(com.example.aop.annotation.RetryableCall)")
    public Object retry(ProceedingJoinPoint pjp) throws Throwable {
        int maxAttempts = 3;
        log.info("enter retry, max retry {}", maxAttempts);
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                log.info("current retry {}", attempt);
                return pjp.proceed();
            } catch (RuntimeException ex) {
                log.info("exception!!");
                if (attempt == maxAttempts) throw ex;
            }
        }
        throw new IllegalStateException("Unreachable");
    }
}
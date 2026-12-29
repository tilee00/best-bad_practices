package com.example.aop.service;

import com.example.aop.annotation.RetryableCall;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Getter
@Service
public class FlakyService {

    private int calls = 0;

    @RetryableCall
    public String work(int failTimes) {
        calls++;
        if (calls <= failTimes) {
            throw new RuntimeException("Boom on call " + calls);
        }
        return "OK on call " + calls;
    }

    public void reset() {
        calls = 0;
    }
}
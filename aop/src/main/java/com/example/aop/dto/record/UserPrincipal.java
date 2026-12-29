package com.example.aop.dto.record;

import java.util.Set;

public record UserPrincipal(String userId, Set<String> roles) {
    public boolean hasRole(String role) {
        return roles.contains(role);
    }
}
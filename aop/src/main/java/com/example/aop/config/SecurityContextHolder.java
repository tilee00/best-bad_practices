package com.example.aop.config;

import com.example.aop.exception.AccessDeniedException;
import com.example.aop.dto.record.UserPrincipal;

/*
 *  this class set and get who is the current login user
 */

public final class SecurityContextHolder {
    private static final ThreadLocal<UserPrincipal> CURRENT = new ThreadLocal<>();

    public static void set(UserPrincipal principal) {
        CURRENT.set(principal);
    }

    public static UserPrincipal get() {
        UserPrincipal p = CURRENT.get();
        if (p == null) {
            throw new AccessDeniedException("No authenticated user in context");
        }
        return p;
    }

    public static void clear() {
        CURRENT.remove();
    }
}
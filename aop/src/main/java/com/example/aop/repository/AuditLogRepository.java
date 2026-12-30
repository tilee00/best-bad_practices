package com.example.aop.repository;

import com.example.aop.dto.record.AuditEntry;
import org.springframework.stereotype.Repository;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class AuditLogRepository {
    private final List<AuditEntry> entries = new CopyOnWriteArrayList<>();

    public void append(AuditEntry entry) {
        entries.add(entry);
    }

    public List<AuditEntry> findAll() {
        return List.copyOf(entries);
    }

    /*
     * a tamper-evidence check: if someone later alters a stored field, recomputing
     * the digest won't match the stored proof.
     */
    public static String digest(String raw) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(raw.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new IllegalStateException("Hash failed", e);
        }
    }
}
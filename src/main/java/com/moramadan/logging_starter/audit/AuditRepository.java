package com.moramadan.logging_starter.audit;

public interface AuditRepository {
    void save(AuditEvent event);
}
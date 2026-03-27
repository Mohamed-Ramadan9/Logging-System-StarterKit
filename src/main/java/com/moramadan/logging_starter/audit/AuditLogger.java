package com.moramadan.logging_starter.audit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuditLogger {

    private final AuditRepository repo;

    public AuditLogger(AuditRepository repo) {
        this.repo = repo;
    }

    public void log(AuditEvent event) {
        repo.save(event); // persistent
    }
}

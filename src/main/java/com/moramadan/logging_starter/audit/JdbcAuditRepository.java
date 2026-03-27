package com.moramadan.logging_starter.audit;

import org.springframework.jdbc.core.JdbcTemplate;

public class JdbcAuditRepository implements AuditRepository {

    private final JdbcTemplate jdbc;

    public JdbcAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void save(AuditEvent e) {
        jdbc.update("""
            INSERT INTO audit_logs(user_id, action, entity, status, created_at)
            VALUES (?, ?, ?, ?, ?)
        """,
                e.getUserId(),
                e.getAction(),
                e.getEntity(),
                e.getStatus(),
                e.getTimestamp());
    }
}

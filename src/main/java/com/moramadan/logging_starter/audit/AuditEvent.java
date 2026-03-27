package com.moramadan.logging_starter.audit;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AuditEvent {

    private String userId;
    private String action;
    private String entity;
    private String status;
    private LocalDateTime timestamp;

    // getters/setters
}
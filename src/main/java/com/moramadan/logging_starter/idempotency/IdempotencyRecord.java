package com.moramadan.logging_starter.idempotency;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class IdempotencyRecord {

    private String key;
    private String responseBody;
    private int status;
    private LocalDateTime createdAt;

    // getters & setters
}

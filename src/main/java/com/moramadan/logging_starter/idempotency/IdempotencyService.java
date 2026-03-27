package com.moramadan.logging_starter.idempotency;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
@Service
public class IdempotencyService {

    private final RedisIdempotencyRepository repo;

    public IdempotencyService(RedisIdempotencyRepository repo) {
        this.repo = repo;
    }

    public Optional<IdempotencyRecord> get(String key) {
        return repo.findByKey(key);
    }

    public boolean tryLock(String key) {
        return repo.tryLock(key);
    }

    public void releaseLock(String key) {
        repo.releaseLock(key);
    }

    public void save(String key, String body, int status) {
        IdempotencyRecord record = new IdempotencyRecord();
        record.setKey(key);
        record.setResponseBody(body);
        record.setStatus(status);
        repo.save(record);
    }
}

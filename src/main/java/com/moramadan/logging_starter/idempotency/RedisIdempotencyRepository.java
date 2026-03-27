package com.moramadan.logging_starter.idempotency;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class RedisIdempotencyRepository implements IdempotencyRepository{

    private final StringRedisTemplate redis;
    @Override
    public Optional<IdempotencyRecord> findByKey(String key) {
       String value = redis.opsForValue().get(key);
       if(value==null) return Optional.empty();
       String[] parts = value.split("::" , 2);
        IdempotencyRecord record = new IdempotencyRecord();
        record.setKey(key);
        record.setStatus(Integer.parseInt(parts[0]));
        record.setResponseBody(parts[1]);

        return Optional.of(record);
    }

    @Override
    public void save(IdempotencyRecord record) {
        String value = record.getStatus() + "::" + record.getResponseBody();

        redis.opsForValue().set(
                record.getKey(),
                value,
                Duration.ofHours(24) // TTL
        );
    }
    public boolean tryLock(String key) {
        return Boolean.TRUE.equals(
                redis.opsForValue().setIfAbsent(key + ":lock", "1", Duration.ofMinutes(5))
        );
    }

    public void releaseLock(String key) {
        redis.delete(key + ":lock");
    }
}

package com.moramadan.logging_starter.idempotency;

import java.util.Optional;

public interface IdempotencyRepository {

    Optional<IdempotencyRecord> findByKey(String key);

    void save(IdempotencyRecord record);
}

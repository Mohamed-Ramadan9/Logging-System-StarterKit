package com.moramadan.logging_starter.config;

import com.moramadan.logging_starter.aspect.ServiceLoggingAspect;
import com.moramadan.logging_starter.audit.AuditLogger;
import com.moramadan.logging_starter.audit.AuditRepository;
import com.moramadan.logging_starter.audit.JdbcAuditRepository;
import com.moramadan.logging_starter.filter.CorrelationIdFilter;
import com.moramadan.logging_starter.filter.EnterpriseLoggingFilter;
import com.moramadan.logging_starter.idempotency.IdempotencyFilter;
import com.moramadan.logging_starter.idempotency.IdempotencyService;
import com.moramadan.logging_starter.idempotency.RedisIdempotencyRepository;
import com.moramadan.logging_starter.interceptor.HttpClientLoggingInterceptor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
@EnableConfigurationProperties(LoggingProperties.class)
public class LoggingAutoConfiguration {

    @Bean
    public CorrelationIdFilter correlationIdFilter() {
        return new CorrelationIdFilter();
    }

    @Bean
    public EnterpriseLoggingFilter loggingFilter() {
        return new EnterpriseLoggingFilter();
    }

    @Bean
    public ServiceLoggingAspect serviceLoggingAspect() {
        return new ServiceLoggingAspect();
    }

    @Bean
    public HttpClientLoggingInterceptor interceptor() {
        return new HttpClientLoggingInterceptor();
    }

    @Bean
    public AuditLogger auditLogger(AuditRepository auditRepository) {
        return new AuditLogger(auditRepository);
    }

    @ConditionalOnClass(JdbcTemplate.class)
    @Bean
    public AuditRepository auditRepository(JdbcTemplate jdbc) {
        return new JdbcAuditRepository(jdbc);
    }

    @Bean
    public IdempotencyService idempotencyService(RedisIdempotencyRepository repo) {
        return new IdempotencyService(repo);
    }

    @Bean
    public IdempotencyFilter idempotencyFilter(IdempotencyService service) {
        return new IdempotencyFilter(service);
    }
}
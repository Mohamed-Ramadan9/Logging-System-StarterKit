package com.moramadan.logging_starter.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ServiceLoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(ServiceLoggingAspect.class);

    @Around("execution(* com..service..*(..))")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        try {
            Object result = joinPoint.proceed();

            log.info("SERVICE {} took {}ms",
                    joinPoint.getSignature().toShortString(),
                    System.currentTimeMillis() - start);

            return result;

        } catch (Exception e) {

            log.error("SERVICE ERROR {}",
                    joinPoint.getSignature().toShortString(),
                    e);

            throw e;
        }
    }

}

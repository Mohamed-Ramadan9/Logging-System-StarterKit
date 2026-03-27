package com.moramadan.logging_starter.idempotency;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.util.Optional;

public class IdempotencyFilter extends OncePerRequestFilter {
    private final IdempotencyService service;

    public IdempotencyFilter(IdempotencyService service) {
        this.service = service;
    }



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {

        String key = request.getHeader("Idempotency-Key");

        if(key == null)
        {
            chain.doFilter(request, response);
            return;
        }
        // 1. Check existing
        Optional<IdempotencyRecord> existing = service.get(key);
        if (existing.isPresent()) {
            response.setStatus(existing.get().getStatus());
            response.getWriter().write(existing.get().getResponseBody());
            return;
        }
        // 2. Acquire lock
        if (!service.tryLock(key)) {
            response.setStatus(409);
            response.getWriter().write("Duplicate request in progress");
            return;
        }

        ContentCachingResponseWrapper wrapper = new ContentCachingResponseWrapper(response);
        try {
            chain.doFilter(request , response);
            String body = new String(wrapper.getContentAsByteArray());
            service.save(key , body , wrapper.getStatus());
        } finally {
            service.releaseLock(key);
        }
        wrapper.copyBodyToResponse();
    }
}

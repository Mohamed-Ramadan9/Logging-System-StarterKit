package com.moramadan.logging_starter.filter;

import com.moramadan.logging_starter.security.SensitiveDataMasker;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class EnterpriseLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(EnterpriseLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        long start = System.currentTimeMillis();

        ContentCachingRequestWrapper req = new ContentCachingRequestWrapper(request);
        ContentCachingResponseWrapper res = new ContentCachingResponseWrapper(response);

        filterChain.doFilter(req, res);

        long duration = System.currentTimeMillis() - start;

        String body = new String(req.getContentAsByteArray(), StandardCharsets.UTF_8);

        if (body.length() > 3000) {
            body = body.substring(0, 3000) + "...";
        }

        if (request.getContentType() != null &&
                request.getContentType().contains("multipart")) {
            body = "[BINARY CONTENT]";
        }
        body = SensitiveDataMasker.mask(body);

        log.info("HTTP {} {} status={} duration={}ms",
                req.getMethod(),
                req.getRequestURI(),
                res.getStatus(),
                duration);

        res.copyBodyToResponse();

    }
}

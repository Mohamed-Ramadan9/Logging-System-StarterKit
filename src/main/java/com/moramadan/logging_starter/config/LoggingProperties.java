package com.moramadan.logging_starter.config;

import org.springframework.boot.context.properties.ConfigurationProperties;


    @ConfigurationProperties(prefix = "logging.custom")
    public class LoggingProperties {

        private boolean enabled = true;
        private boolean logRequestBody = false;
        private boolean logResponseBody = false;

        public boolean isEnabled() { return enabled; }
        public void setEnabled(boolean enabled) { this.enabled = enabled; }

        public boolean isLogRequestBody() { return logRequestBody; }
        public void setLogRequestBody(boolean logRequestBody) { this.logRequestBody = logRequestBody; }

        public boolean isLogResponseBody() { return logResponseBody; }
        public void setLogResponseBody(boolean logResponseBody) { this.logResponseBody = logResponseBody; }
    }


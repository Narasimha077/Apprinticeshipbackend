package com.cts.springboot.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private Map<String, String> validationErrors;

    public ErrorResponse() {}

    public LocalDateTime getTimestamp() { return timestamp; }
    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMessage() { return message; }
    public String getPath() { return path; }
    public Map<String, String> getValidationErrors() { return validationErrors; }

    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setStatus(int status) { this.status = status; }
    public void setError(String error) { this.error = error; }
    public void setMessage(String message) { this.message = message; }
    public void setPath(String path) { this.path = path; }
    public void setValidationErrors(Map<String, String> v) { this.validationErrors = v; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {

        private LocalDateTime timestamp;
        private int status;
        private String error;
        private String message;
        private String path;
        private Map<String, String> validationErrors;

        public Builder timestamp(LocalDateTime t) { this.timestamp = t; return this; }
        public Builder status(int s) { this.status = s; return this; }
        public Builder error(String e) { this.error = e; return this; }
        public Builder message(String m) { this.message = m; return this; }
        public Builder path(String p) { this.path = p; return this; }
        public Builder validationErrors(Map<String, String> v) { this.validationErrors = v; return this; }

        public ErrorResponse build() {
            ErrorResponse r = new ErrorResponse();
            r.timestamp = this.timestamp;
            r.status = this.status;
            r.error = this.error;
            r.message = this.message;
            r.path = this.path;
            r.validationErrors = this.validationErrors;
            return r;
        }
    }
}

package com.cts.springboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class OJTLogAlreadyConfirmedException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Long logId;

    public OJTLogAlreadyConfirmedException(Long logId) {
        super(String.format("OJT log with id '%d' has already been confirmed", logId));
        this.logId = logId;
    }

    public Long getLogId() { return logId; }
}

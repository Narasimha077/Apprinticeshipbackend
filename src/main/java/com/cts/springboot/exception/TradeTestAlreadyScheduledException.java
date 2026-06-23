package com.cts.springboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class TradeTestAlreadyScheduledException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Long batchId;

    public TradeTestAlreadyScheduledException(Long batchId) {
        super(String.format("A trade test is already scheduled for batch '%d'", batchId));
        this.batchId = batchId;
    }

    public Long getBatchId() { return batchId; }
}

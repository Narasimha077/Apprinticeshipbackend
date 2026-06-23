package com.cts.springboot.exception;

public class InvalidStatusTransitionException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final String entity;
    private final String fromStatus;
    private final String toStatus;

    public InvalidStatusTransitionException(String entity, String fromStatus, String toStatus) {
        super(String.format("Cannot transition %s from '%s' to '%s'", entity, fromStatus, toStatus));
        this.entity = entity;
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
    }

    public String getEntity() { return entity; }
    public String getFromStatus() { return fromStatus; }
    public String getToStatus() { return toStatus; }
}

package com.cts.springboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class PlacementAlreadyActiveException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Long traineeId;

    public PlacementAlreadyActiveException(Long traineeId) {
        super(String.format("Trainee '%d' already has an active placement", traineeId));
        this.traineeId = traineeId;
    }

    public Long getTraineeId() { return traineeId; }
}

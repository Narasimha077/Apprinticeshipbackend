package com.cts.springboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class CertificateAlreadyIssuedException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Long traineeId;
    private final Long courseId;

    public CertificateAlreadyIssuedException(Long traineeId, Long courseId) {
        super(String.format("Certificate already issued for trainee '%d' in course '%d'", traineeId, courseId));
        this.traineeId = traineeId;
        this.courseId = courseId;
    }

    public Long getTraineeId() { return traineeId; }
    public Long getCourseId() { return courseId; }
}

package com.cts.springboot.repository;

import com.cts.springboot.model.CourseEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseEnrollmentRepository extends JpaRepository<CourseEnrollment, Long> {

    List<CourseEnrollment> findByTrainee_TraineeID(Long traineeID);

    List<CourseEnrollment> findByCourse_CourseID(Long courseID);

    List<CourseEnrollment> findByBatch_BatchID(Long batchID);

    List<CourseEnrollment> findByStatus(CourseEnrollment.EnrollmentStatus status);

    Optional<CourseEnrollment> findByTrainee_TraineeIDAndCourse_CourseID(Long traineeID, Long courseID);

    List<CourseEnrollment> findByTrainee_TraineeIDAndStatus(Long traineeID, CourseEnrollment.EnrollmentStatus status);

    long countByBatch_BatchID(Long batchID);
}

package com.cts.springboot.repository;

import com.cts.springboot.model.Trainee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TraineeRepository extends JpaRepository<Trainee, Long> {

    Optional<Trainee> findByUser_UserID(Long userID);

    List<Trainee> findByStatus(Trainee.TraineeStatus status);

    List<Trainee> findByGender(String gender);

    List<Trainee> findByEducationLevel(String educationLevel);

    Optional<Trainee> findByPhone(String phone);
}

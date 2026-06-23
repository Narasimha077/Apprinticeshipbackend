package com.cts.springboot.repository;

import com.cts.springboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByRole(User.Role role);

    Optional<User> findByEmail(String email);

    List<User> findByStatus(User.UserStatus status);

    boolean existsByEmail(String email);
}

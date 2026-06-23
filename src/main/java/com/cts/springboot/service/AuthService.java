package com.cts.springboot.service;

import com.cts.springboot.controller.AuthController.LoginRequest;
import com.cts.springboot.controller.AuthController.RegisterRequest;
import com.cts.springboot.model.Employer;
import com.cts.springboot.model.Trainee;
import com.cts.springboot.model.User;
import com.cts.springboot.repository.EmployerRepository;
import com.cts.springboot.repository.TraineeRepository;
import com.cts.springboot.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final TraineeRepository traineeRepository;
    private final EmployerRepository employerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository,
                       TraineeRepository traineeRepository,
                       EmployerRepository employerRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.traineeRepository = traineeRepository;
        this.employerRepository = employerRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public User register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already registered: " + request.email());
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setPhone(request.phone());
        user.setRole(request.role());
        user.setInstituteID(request.instituteID());
        user.setStatus(User.UserStatus.ACTIVE);
        User savedUser = userRepository.save(user);

        // Auto-create Trainee profile when role is TRAINEE
        if (savedUser.getRole() == User.Role.TRAINEE) {
            Trainee trainee = new Trainee();
            trainee.setUser(savedUser);
            trainee.setName(savedUser.getName());
            trainee.setPhone(savedUser.getPhone());
            trainee.setStatus(Trainee.TraineeStatus.ACTIVE);
            traineeRepository.save(trainee);
        }

        // Auto-create Employer profile when role is EMPLOYER
        if (savedUser.getRole() == User.Role.EMPLOYER) {
            Employer employer = new Employer();
            employer.setUser(savedUser);
            employer.setContactPerson(savedUser.getName());
            employer.setStatus(Employer.EmployerStatus.ACTIVE);
            employerRepository.save(employer);
        }

        return savedUser;
    }

    public User login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );
        return userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("User not found: " + request.email()));
    }
}

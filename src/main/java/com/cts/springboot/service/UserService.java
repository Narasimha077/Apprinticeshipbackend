package com.cts.springboot.service;

import com.cts.springboot.dto.UserDTO;
import com.cts.springboot.model.User;
import com.cts.springboot.repository.TraineeRepository;
import com.cts.springboot.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TraineeRepository traineeRepository;

    @PersistenceContext
    private EntityManager em;

    public UserService(UserRepository userRepository, TraineeRepository traineeRepository) {
        this.userRepository = userRepository;
        this.traineeRepository = traineeRepository;
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public UserDTO getUserById(Long id) {
        return UserDTO.fromEntity(userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id)));
    }

    public User getRawUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    public UserDTO createUser(User user) {
        return UserDTO.fromEntity(userRepository.save(user));
    }

    public UserDTO updateUser(Long id, User u) {
        User e = getRawUserById(id);
        e.setName(u.getName());
        e.setEmail(u.getEmail());
        e.setPhone(u.getPhone());
        e.setRole(u.getRole());
        e.setStatus(u.getStatus());
        e.setInstituteID(u.getInstituteID());
        return UserDTO.fromEntity(userRepository.save(e));
    }

    @Transactional
    public void deleteUser(Long id) {
        em.createQuery("DELETE FROM Notification n WHERE n.user.userID = :uid")
                .setParameter("uid", id).executeUpdate();
        traineeRepository.findByUser_UserID(id).ifPresent(trainee -> {
            Long tid = trainee.getTraineeID();
            em.createQuery("DELETE FROM TradeCertificate c WHERE c.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.createQuery("DELETE FROM TradeTestResult r WHERE r.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.createQuery("DELETE FROM CompetencyResult r WHERE r.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.createQuery("DELETE FROM StipendDisbursement s WHERE s.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.createQuery("DELETE FROM OJTAttendanceSummary a WHERE a.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.createQuery("DELETE FROM OJTLog o WHERE o.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.createQuery("DELETE FROM Placement p WHERE p.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.createQuery("DELETE FROM CourseEnrollment e WHERE e.trainee.traineeID = :tid").setParameter("tid", tid).executeUpdate();
            em.flush();
            em.createQuery("DELETE FROM Trainee t WHERE t.traineeID = :tid").setParameter("tid", tid).executeUpdate();
        });
        userRepository.deleteById(id);
    }

    public List<UserDTO> getUsersByRole(User.Role role) {
        return userRepository.findByRole(role).stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }
}

package com.storeflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.storeflow.entity.User;
import com.storeflow.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // CREATE USER
    // =========================
    public User saveUser(User user) {

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        if (user.getStatus() == null ||
                user.getStatus().isBlank()) {

            user.setStatus("ACTIVE");
        }

        return userRepository.save(user);
    }

    // =========================
    // GET ALL USERS
    // =========================
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // =========================
    // GET USER BY ID
    // =========================
    public Optional<User> getUserById(int id) {
        return userRepository.findById(id);
    }

    // =========================
    // GET USER BY USERNAME
    // =========================
    public Optional<User> getUserByUsername(
            String username) {

        return userRepository.findByUsername(username);
    }

    // =========================
    // UPDATE USER
    // =========================
    public User updateUser(int id, User user) {

        User existingUser =
                userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(user.getRole());
        existingUser.setEmployeeId(user.getEmployeeId());
        existingUser.setStatus(user.getStatus());

        // Encrypt only when a new password is provided
        if (user.getPassword() != null &&
                !user.getPassword().isBlank()) {

            existingUser.setPassword(
                    passwordEncoder.encode(user.getPassword())
            );
        }

        return userRepository.save(existingUser);
    }

    // =========================
    // DEACTIVATE USER
    // =========================
    public String deactivateUser(int id) {

        User user =
                userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        user.setStatus("INACTIVE");

        userRepository.save(user);

        return "User Deactivated Successfully";
    }
}
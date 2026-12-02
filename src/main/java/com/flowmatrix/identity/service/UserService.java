package com.flowmatrix.identity.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flowmatrix.identity.entity.User;
import com.flowmatrix.identity.repository.UserRepository;
import com.flowmatrix.identity.exception.InvalidCredentialsException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    

    // Register a new user
    @Transactional
    public User registerUser(User user) {

        // Normalize email
        user.setEmail(user.getEmail().trim().toLowerCase());

        // Check whether email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException(
                "Email is already registered!"
            );
        }

        // Encrypt password before saving
        user.setPassword(
            passwordEncoder.encode(user.getPassword())
        );

        // Save user in database
        return userRepository.save(user);
    }

    // Find user by email
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email.trim().toLowerCase());
    }

    // Find user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    @Transactional
    public User updateUser(Long id, String fullName, String phoneNumber) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        user.setFullName(fullName.trim());
        user.setPhoneNumber(phoneNumber);

        return userRepository.save(user);
    }
    
    @Transactional
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        userRepository.delete(user);
    }
    

    // Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public User authenticateUser(String email, String rawPassword) {

        User user = userRepository
                .findByEmail(email.trim().toLowerCase())
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid email or password"));

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new InvalidCredentialsException(
                    "Invalid email or password");
        }

        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new IllegalStateException("User account is inactive");
        }

        return user;
    }
   
}
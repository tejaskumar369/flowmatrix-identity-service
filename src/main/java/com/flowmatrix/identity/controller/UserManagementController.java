package com.flowmatrix.identity.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import com.flowmatrix.identity.dto.UpdateUserRequest;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.flowmatrix.identity.entity.User;
import com.flowmatrix.identity.service.UserService;

import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/v1/users")
public class UserManagementController {

    private final UserService userService;

    public UserManagementController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(
            @PathVariable Long id,
            Authentication authentication) {

        User user = userService.getUserById(id).orElse(null);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }

        if (!user.getEmail().equals(authentication.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message",
                            "You are not allowed to view this user's profile"));
        }

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", user.getId());
        response.put("fullName", user.getFullName());
        response.put("email", user.getEmail());
        response.put("phoneNumber", user.getPhoneNumber());
        response.put("role", user.getRole());
        response.put("active", user.getActive());
        response.put("createdAt", user.getCreatedAt());

        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request,
            Authentication authentication) {

        User existingUser = userService.getUserById(id).orElse(null);

        if (existingUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }

        if (!existingUser.getEmail().equals(authentication.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message",
                            "You are not allowed to update this user's profile"));
        }

        User updatedUser = userService.updateUser(
                id,
                request.getFullName(),
                request.getPhoneNumber()
        );

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "User profile updated successfully");
        response.put("id", updatedUser.getId());
        response.put("fullName", updatedUser.getFullName());
        response.put("email", updatedUser.getEmail());
        response.put("phoneNumber", updatedUser.getPhoneNumber());

        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(
            @PathVariable Long id,
            Authentication authentication) {

        User existingUser = userService.getUserById(id).orElse(null);

        if (existingUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found"));
        }

        if (!existingUser.getEmail().equals(authentication.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message",
                            "You are not allowed to delete this user's account"));
        }

        userService.deleteUser(id);

        return ResponseEntity.ok(
                Map.of("message", "User account deleted successfully"));
    }
}
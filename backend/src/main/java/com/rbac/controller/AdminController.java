package com.rbac.controller;

import com.rbac.dto.AuthDTOs.*;
import com.rbac.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(name = "Admin", description = "Endpoints accessible by ADMIN role only")
@SecurityRequirement(name = "bearerAuth")
public class AdminController {

    private final UserService userService;

    @GetMapping("/dashboard")
    @Operation(summary = "Admin dashboard with statistics")
    public ResponseEntity<ApiResponseDTO<Object>> getAdminDashboard() {
        long totalUsers = userService.getTotalUserCount();
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", totalUsers);
        stats.put("serverStatus", "Running");
        stats.put("version", "1.0.0");

        return ResponseEntity.ok(
                ApiResponseDTO.<Object>builder()
                        .success(true)
                        .message("Admin dashboard data retrieved")
                        .data(stats)
                        .build()
        );
    }

    @GetMapping("/users")
    @Operation(summary = "Get all registered users")
    public ResponseEntity<ApiResponseDTO<List<UserProfileDTO>>> getAllUsers() {
        List<UserProfileDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(
                ApiResponseDTO.<List<UserProfileDTO>>builder()
                        .success(true)
                        .message("Users retrieved successfully")
                        .data(users)
                        .build()
        );
    }

    @GetMapping("/users/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            UserProfileDTO user = userService.getUserById(id);
            return ResponseEntity.ok(
                    ApiResponseDTO.<UserProfileDTO>builder()
                            .success(true)
                            .message("User retrieved successfully")
                            .data(user)
                            .build()
            );
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/users/{id}")
    @Operation(summary = "Delete a user by ID")
    public ResponseEntity<ApiResponseDTO<Void>> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok(
                    ApiResponseDTO.<Void>builder()
                            .success(true)
                            .message("User deleted successfully")
                            .build()
            );
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

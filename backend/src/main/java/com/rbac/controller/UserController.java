package com.rbac.controller;

import com.rbac.dto.AuthDTOs.*;
import com.rbac.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "User", description = "Endpoints accessible by USER and ADMIN roles")
@SecurityRequirement(name = "bearerAuth")
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    @Operation(summary = "Get current user profile")
    public ResponseEntity<ApiResponseDTO<UserProfileDTO>> getProfile() {
        UserProfileDTO profile = userService.getCurrentUserProfile();
        return ResponseEntity.ok(
                ApiResponseDTO.<UserProfileDTO>builder()
                        .success(true)
                        .message("Profile retrieved successfully")
                        .data(profile)
                        .build()
        );
    }

    @GetMapping("/dashboard")
    @Operation(summary = "User dashboard data")
    public ResponseEntity<ApiResponseDTO<Object>> getDashboard() {
        UserProfileDTO profile = userService.getCurrentUserProfile();
        var dashboardData = new java.util.HashMap<String, Object>();
        dashboardData.put("profile", profile);
        dashboardData.put("message", "Welcome to your dashboard, " + profile.getName() + "!");
        dashboardData.put("role", profile.getRole());

        return ResponseEntity.ok(
                ApiResponseDTO.<Object>builder()
                        .success(true)
                        .message("Dashboard data retrieved")
                        .data(dashboardData)
                        .build()
        );
    }
}

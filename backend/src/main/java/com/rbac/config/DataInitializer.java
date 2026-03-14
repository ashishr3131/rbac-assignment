package com.rbac.config;

import com.rbac.entity.Role;
import com.rbac.entity.User;
import com.rbac.repository.RoleRepository;
import com.rbac.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role userRole = roleRepository.findByRoleName(Role.RoleName.ROLE_USER)
                .orElseGet(() -> roleRepository.save(
                        Role.builder().roleName(Role.RoleName.ROLE_USER).build()
                ));

        Role adminRole = roleRepository.findByRoleName(Role.RoleName.ROLE_ADMIN)
                .orElseGet(() -> roleRepository.save(
                        Role.builder().roleName(Role.RoleName.ROLE_ADMIN).build()
                ));
        if (!userRepository.existsByEmail("admin@rbac.com")) {
            User admin = User.builder()
                    .name("System Admin")
                    .email("admin@rbac.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(adminRole)
                    .build();
            userRepository.save(admin);
            log.info("Default admin user created: admin@rbac.com / admin123");
        }
        if (!userRepository.existsByEmail("user@rbac.com")) {
            User user = User.builder()
                    .name("Regular User")
                    .email("user@rbac.com")
                    .password(passwordEncoder.encode("user123"))
                    .role(userRole)
                    .build();
            userRepository.save(user);
            log.info("Default regular user created: user@rbac.com / user123");
        }

        log.info("Data initialization complete.");
    }
}

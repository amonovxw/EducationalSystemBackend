package com.example.backend.data;

import com.example.backend.entity.Role;
import com.example.backend.entity.User;
import com.example.backend.repository.RoleRepo;
import com.example.backend.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class Loader implements CommandLineRunner {

    private final RoleRepo roleRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        List<Role> all = roleRepo.findAll();
        if (all.isEmpty()) {
            List<Role> roles = List.of(
                    Role.builder()
                            .roleName("ROLE_ADMIN")
                            .build(),
                    Role.builder()
                            .roleName("ROLE_USER")
                            .build()
            );
            roleRepo.saveAll(roles);
        }

        if (userRepo.findAll().isEmpty()) {
            Role userRole = roleRepo.findByName("ROLE_USER").orElseThrow();
            Role roleAdmin = roleRepo.findByName("ROLE_ADMIN").orElseThrow();
            User admin = User.builder()
                    .email("webfirdavs@gmail.com")
                    .roles(List.of(roleAdmin))
                    .fullName("Admin")
                    .password(passwordEncoder.encode("admin123"))
                    .phone("+998500065852")
                    .build();

            User user = User.builder()
                    .email("user@gmail.com")
                    .roles(List.of(userRole))
                    .fullName("User")
                    .password(passwordEncoder.encode("user123"))
                    .phone("+99893140997")
                    .build();
            userRepo.saveAll(List.of(admin, user));
        }
    }
}

package com.example.backend.service.impl.user;

import com.example.backend.dto.LoginDto;
import com.example.backend.dto.LoginResponseDto;
import com.example.backend.dto.RegisterDto;
import com.example.backend.entity.Role;
import com.example.backend.entity.User;
import com.example.backend.repository.RoleRepo;
import com.example.backend.repository.UserRepo;
import com.example.backend.service.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepo roleRepo;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public ResponseEntity<?> login(LoginDto loginDto) {
        if (loginDto.getEmail() == null || loginDto.getEmail().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email is empty or null");
        }
        if (loginDto.getPassword() == null || loginDto.getPassword().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Password is empty or null");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
        );

        Optional<User> optionalUser = userRepo.findByEmail(loginDto.getEmail());
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Bunday foydalanuvchi mavjud emas!");
        }

        User user = optionalUser.get();

        List<String> roles = user.getRoles().stream()
                .map(Role::getRoleName)
                .collect(Collectors.toList());

        String accessToken = jwtService.generateToken(user.getEmail(), roles);
        String refreshToken = jwtService.generateRefreshToken(user.getEmail());

        LoginResponseDto response = new LoginResponseDto(
                accessToken,
                refreshToken,
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                roles
        );

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> register(RegisterDto registerDto) {
        if (registerDto.getEmail() == null || registerDto.getPassword() == null ||
                registerDto.getPhone() == null || registerDto.getFullName() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Email or password is empty or null");
        }

        Optional<User> byEmail = userRepo.findByEmail(registerDto.getEmail());
        if (byEmail.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("This email already exists!");
        }

        User user = new User();
        user.setFullName(registerDto.getFullName());
        user.setEmail(registerDto.getEmail());
        user.setPhone(registerDto.getPhone());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Role userRole = roleRepo.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role doesn't exist"));

        user.setRoles(List.of(userRole));
        userRepo.save(user);

        List<String> roles = user.getRoles().stream()
                .map(Role::getRoleName)
                .collect(Collectors.toList());

        String accessToken = jwtService.generateToken(user.getEmail(), roles);
        String refreshToken = jwtService.generateRefreshToken(user.getEmail());

        LoginResponseDto response = new LoginResponseDto(
                accessToken,
                refreshToken,
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                roles
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

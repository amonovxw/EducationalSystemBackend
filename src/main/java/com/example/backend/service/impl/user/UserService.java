package com.example.backend.service.impl.user;

import com.example.backend.dto.LoginDto;
import com.example.backend.dto.RegisterDto;
import org.springframework.http.ResponseEntity;

public interface UserService {
    ResponseEntity<?> login(LoginDto loginDto);
    ResponseEntity<?> register(RegisterDto registerDto);
}

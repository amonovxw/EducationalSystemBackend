package com.example.backend.dto;

import lombok.Data;

@Data
public class RegisterDto {
    String fullName;
    String email;
    String password;
    String phone;
}

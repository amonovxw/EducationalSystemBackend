package com.example.backend.service.jwt;

import javax.crypto.SecretKey;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

import java.util.List;

public interface JwtService {

    SecretKey signWithSecretKey();

    Jws<Claims> extractJwt(String jwt);

    String generateToken(String email, List<String> roles);

    String generateRefreshToken(String id);
}

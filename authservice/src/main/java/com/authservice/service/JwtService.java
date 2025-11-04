package com.authservice.service;

import java.util.Date;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
public class JwtService {

    private static final String SECRET_KEY = "a-very-strong-secret-key-at-least-32-chars!"; 
    private static final long EXPIRATION_TIME = 86400000; // 1 day

    // 1️⃣ Generate JWT token
    public String generateToken(String username, String role) {
        return JWT.create()
                .withSubject(username)          // username
                .withClaim("role", role)        // role
                .withIssuedAt(new Date())       // issued at now
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // expiry
                .sign(Algorithm.HMAC256(SECRET_KEY));
    }

    // 2️⃣ Get username (subject) from token
    public String validateTokenAndRetrieveSubject(String token) {
        return JWT.require(Algorithm.HMAC256(SECRET_KEY))
                .build()
                .verify(token)
                .getSubject();
    }

    // 3️⃣ Get role from token
//    public String getRoleFromToken(String token) {
//        return JWT.require(Algorithm.HMAC256(SECRET_KEY))
//                .build()
//                .verify(token)
//                .getClaim("role")
//                .asString();
//    }
}

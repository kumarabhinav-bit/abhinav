package com.abhinav.portfolio.controller;

import com.abhinav.portfolio.dto.AuthRequest;
import com.abhinav.portfolio.dto.AuthResponse;
import com.abhinav.portfolio.security.JwtTokenUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtTokenUtil jwtTokenUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        // Hardcoded admin check
        if ("admin@abhinav.com".equals(request.getUsername()) && "admin123".equals(request.getPassword())) {
            String token = jwtTokenUtil.generateToken(request.getUsername());
            return ResponseEntity.ok(new AuthResponse(token));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }
}

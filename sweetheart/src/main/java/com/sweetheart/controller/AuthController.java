package com.sweetheart.controller;

import com.sweetheart.dto.LoginRequestDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    @Value("${app.shopkeeper.password}")
    private String shopkeeperPassword;

    /**
     * POST /api/auth/login
     * Shopkeeper verifies password to access Orders dashboard
     */
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @Valid @RequestBody LoginRequestDTO dto) {

        if (shopkeeperPassword.equals(dto.getPassword())) {
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Access granted. Welcome, Shopkeeper!"
            ));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
            "success", false,
            "message", "Incorrect password. Access denied."
        ));
    }
}
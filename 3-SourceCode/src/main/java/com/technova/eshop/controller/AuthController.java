package com.technova.eshop.controller;

import com.technova.eshop.dto.AuthResponse;
import com.technova.eshop.dto.LoginRequest;
import com.technova.eshop.dto.RegisterRequest;
import com.technova.eshop.entity.User;
import com.technova.eshop.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/public/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequest request) {
        User user = authService.registerUser(request);
        return new ResponseEntity<>("Đăng ký thành công tài khoản: " + user.getUsername(), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> authenticateUser(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.authenticateUser(request);
        return ResponseEntity.ok(response);
    }
}

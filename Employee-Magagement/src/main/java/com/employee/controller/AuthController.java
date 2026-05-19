package com.employee.controller;

import com.employee.common.CommonResponseBean;
import com.employee.dto.AuthRequest;
import com.employee.dto.AuthResponse;
import com.employee.dto.RegisterRequest;
import com.employee.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public CommonResponseBean register(@Valid @RequestBody RegisterRequest request) {
       return authService.register(request);
    }

    @PostMapping("/login")
    public CommonResponseBean login(@Valid @RequestBody AuthRequest request) {
       return authService.login(request);
    }
}
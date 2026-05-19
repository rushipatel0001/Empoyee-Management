package com.employee.service;

import com.employee.common.CommonResponseBean;
import com.employee.dto.AuthRequest;
import com.employee.dto.AuthResponse;
import com.employee.dto.RegisterRequest;
import com.employee.entity.User;
import com.employee.exception.BadRequestException;
import com.employee.repository.UserRepository;
import com.employee.security.JwtService;
import org.springframework.http.HttpStatusCode;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public CommonResponseBean register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);

        return new CommonResponseBean(true, 200,"User Registered Successfully","");
    }

    public CommonResponseBean login(AuthRequest request) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("User Or Password Are Incorrect !"));

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());

        return new CommonResponseBean(true,200,"",token);
    }
}

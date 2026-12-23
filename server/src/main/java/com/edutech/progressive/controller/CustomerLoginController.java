package com.edutech.progressive.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.dto.LoginRequest;
import com.edutech.progressive.dto.LoginResponse;
import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.jwt.JwtUtil;
import com.edutech.progressive.service.CustomerLoginService;

@RestController
@RequestMapping("/auth")
public class CustomerLoginController {

    private final CustomerLoginService customerLoginService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public CustomerLoginController(
            CustomerLoginService customerLoginService,
            AuthenticationManager authenticationManager,
            JwtUtil jwtUtil) {

        this.customerLoginService = customerLoginService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<Customers> registerUser(
            @RequestBody Customers user) {

        Customers saved = customerLoginService.createUser(user);

        saved.setPassword(null);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @RequestBody LoginRequest loginRequest) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        Customers customer = customerLoginService.getUserByName(
                loginRequest.getUsername()
        );

        String token = jwtUtil.generateToken(
                loginRequest.getUsername()
        );

        LoginResponse response = new LoginResponse(
                token,
                customer.getRole(),
                customer.getCustomerId()
        );

        return ResponseEntity.ok(response);
    }
}
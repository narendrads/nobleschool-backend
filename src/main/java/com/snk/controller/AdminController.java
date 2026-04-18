package com.snk.controller;

import org.springframework.web.bind.annotation.*;

import com.snk.dto.LoginRequest;
import com.snk.service.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AdminController {

    private final AdminService service;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        boolean isValid = service.login(
            request.getUsername(),
            request.getPassword()
        );

        if (isValid) {
            return "Login Success";
        } else {
            return "Invalid Credentials";
        }
    }
}
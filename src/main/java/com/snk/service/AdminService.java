package com.snk.service;

import org.springframework.stereotype.Service;

import com.snk.entity.Admin;
import com.snk.repository.AdminRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository repo;

    public boolean login(String username, String password) {
        return repo.findByUsernameAndPassword(username, password).isPresent();
    }
}
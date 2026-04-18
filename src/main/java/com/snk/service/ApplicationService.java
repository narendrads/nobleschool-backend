package com.snk.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.snk.entity.Application;
import com.snk.repository.ApplicationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository repo;

    public Application save(Application app) {
        app.setAppliedDate(LocalDate.now());
        app.setStatus("PENDING"); // ✅ default
        return repo.save(app);
    }

    public List<Application> getAll() {
        return repo.findAll();
    }
    public List<Application> filter(String classApplied, LocalDate appliedDate, String status) {

        if (classApplied != null && appliedDate != null && status != null) {
            return repo.findByClassAppliedContainingIgnoreCaseAndAppliedDateAndStatus(classApplied, appliedDate, status);
        } 
        else if (classApplied != null && status != null) {
            return repo.findByClassAppliedContainingIgnoreCaseAndStatus(classApplied, status);
        } 
        else if (appliedDate != null && status != null) {
            return repo.findByAppliedDateAndStatus(appliedDate, status);
        } 
        else if (status != null) {
            return repo.findByStatus(status);
        } 
        else if (classApplied != null) {
            return repo.findByClassAppliedContainingIgnoreCase(classApplied);
        } 
        else if (appliedDate != null) {
            return repo.findByAppliedDate(appliedDate);
        } 
        else {
            return repo.findAll();
        }
    }
    public Application getById(Integer id) {
        return repo.findById(id).orElseThrow();
    }
}
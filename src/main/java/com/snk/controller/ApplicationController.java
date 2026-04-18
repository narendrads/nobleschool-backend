package com.snk.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import com.snk.entity.Application;
import com.snk.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ApplicationController {

    private final ApplicationService service;

    @PostMapping
    public Application save(@RequestBody Application app) {
        return service.save(app);
    }

    @GetMapping
    public List<Application> getAll() {
        return service.getAll();
    }

    @GetMapping("/filter")
    public List<Application> filter(
        @RequestParam(required = false) String classApplied,

        @RequestParam(required = false)
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate appliedDate,

        @RequestParam(required = false) String status
    ) {
        return service.filter(classApplied, appliedDate, status);
    }
    @PutMapping("/{id}/status")
    public Application updateStatus(
            @PathVariable Integer id,
            @RequestParam String status
    ) {
        Application app = service.getById(id);
        app.setStatus(status);
        return service.save(app);
    }
    }
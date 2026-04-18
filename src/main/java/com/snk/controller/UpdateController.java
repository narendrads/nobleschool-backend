package com.snk.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.snk.entity.Update;
import com.snk.service.UpdateService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/updates")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UpdateController {

    private final UpdateService service;

    @PostMapping
    public Update save(@RequestBody Update update) {
        return service.save(update);
    }

    @GetMapping
    public List<Update> getAll() {
        return service.getAll();
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Deleted successfully";
    }
    @PutMapping("/{id}")
    public Update update(
        @PathVariable Integer id,
        @RequestBody Update update
    ) {
        return service.update(id, update);
    }
}
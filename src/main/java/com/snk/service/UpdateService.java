package com.snk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.snk.entity.Update;
import com.snk.repository.UpdateRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UpdateService {

    private final UpdateRepository repo;

    public Update save(Update update) {
        return repo.save(update);
    }

   
    public List<Update> getAll() {
        return repo.findAllByOrderByIdDesc(); // latest first 🔥
    }
    public void delete(Integer id) {
        repo.deleteById(id);
    }
    public Update update(Integer id, Update newData) {
        Update existing = repo.findById(id).orElseThrow();

        existing.setTitle(newData.getTitle());
        existing.setDescription(newData.getDescription());

        return repo.save(existing);
    }
}
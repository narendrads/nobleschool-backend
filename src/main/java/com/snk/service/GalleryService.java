package com.snk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.snk.entity.Gallery;
import com.snk.repository.GalleryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GalleryService {

    private final GalleryRepository repo;

    public Gallery save(Gallery gallery) {
        return repo.save(gallery);
    }

    public List<Gallery> getAll() {
        return repo.findAll();
    }
    public Gallery getById(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
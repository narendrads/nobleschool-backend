package com.snk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.snk.entity.Gallery;

public interface GalleryRepository extends JpaRepository<Gallery, Integer> {
}
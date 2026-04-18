package com.snk.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.snk.entity.Gallery;
import com.snk.service.GalleryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/gallery")
@RequiredArgsConstructor

public class GalleryController {

    private final GalleryService service;

    private static final String UPLOAD_DIR = "D:/school-uploads/";

    @PostMapping("/upload")
    public Gallery upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam("category") String category
    ) throws IOException {

        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Unique file name (VERY IMPORTANT)
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        File destination = new File(UPLOAD_DIR + fileName);

        file.transferTo(destination);

        Gallery gallery = new Gallery();

        // PUBLIC URL (IMPORTANT)
        gallery.setImageUrl("http://localhost:8080/uploads/" + fileName);
        gallery.setCategory(category);

        return service.save(gallery);
    }

    @GetMapping
    public List<Gallery> getAll() {
        return service.getAll();
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {

        Gallery gallery = service.getById(id);

        // delete file from folder
        String filePath = "D:/school-uploads/" + new File(gallery.getImageUrl()).getName();
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
        }

        service.delete(id);

        return "Deleted Successfully";
    }
}
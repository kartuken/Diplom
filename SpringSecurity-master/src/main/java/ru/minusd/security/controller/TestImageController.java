package ru.minusd.security.controller;


import org.springframework.core.io.Resource;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.minusd.security.domain.entity.TestImage;
import ru.minusd.security.service.TestImageService;

import java.io.IOException;
import java.nio.file.Files;

@RestController
@RequestMapping("/api/images")
@AllArgsConstructor
public class TestImageController {

    private final TestImageService imageService;

    @PostMapping("/upload")
    public ResponseEntity<TestImage> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            TestImage savedImage = imageService.saveImage(file);
            return ResponseEntity.ok(savedImage);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/view")
    public ResponseEntity<Resource> viewImage(@PathVariable Long id) {
        try {
            Resource resource = imageService.loadAsResource(id);
            String contentType = determineContentType(resource);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, contentType)
                    .body(resource);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    private String determineContentType(Resource resource) {
        try {
            return Files.probeContentType(resource.getFile().toPath());
        } catch (IOException e) {
            return MediaType.APPLICATION_OCTET_STREAM_VALUE;
        }
    }
}

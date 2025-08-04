package ru.minusd.security.service;


import jakarta.annotation.PostConstruct;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.minusd.security.domain.entity.TestImage;
import ru.minusd.security.repository.TestImageRepository;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class TestImageService {
    private final TestImageRepository testImageRepository;
    private final Path rootLocation;

    @PostConstruct
    public void init() throws IOException {
        Files.createDirectories(rootLocation);
    }

    @Autowired
    public TestImageService(TestImageRepository testImageRepository) {
        this.testImageRepository = testImageRepository;
        this.rootLocation = Paths.get("src/main/resources/images");
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }
    public TestImage saveImage(MultipartFile file) throws IOException {
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), rootLocation.resolve(filename));

        TestImage image = new TestImage();
        image.setNameImage(filename);
        return testImageRepository.save(image);
    }

    public Resource loadAsResource(Long id) throws IOException {
        TestImage image = testImageRepository.findById(id)
                .orElseThrow(() -> new FileNotFoundException("Image not found with id: " + id));

        Path filePath = rootLocation.resolve(image.getNameImage()).normalize();
        Resource resource = new UrlResource(filePath.toUri());

        if (!resource.exists() || !resource.isReadable()) {
            throw new FileNotFoundException("Could not read file: " + image.getNameImage());
        }

        return resource;
    }
}

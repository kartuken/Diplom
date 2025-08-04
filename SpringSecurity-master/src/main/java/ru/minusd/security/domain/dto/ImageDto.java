package ru.minusd.security.domain.dto;

import lombok.Data;

@Data
public class ImageDto {
    private Long id;
    private String fileName;
    private String base64Image;  // Само изображение в Base64
    private String contentType;  // Тип файла (image/jpeg, image/png и т.д.)
}

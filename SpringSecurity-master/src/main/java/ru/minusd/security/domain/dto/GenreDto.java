package ru.minusd.security.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class GenreDto {
    @Schema(description = "name genre", example = "Drama")
    @Size(min = 3, max = 50, message = "Drama contains between 3 and 50")
    @NotBlank(message = "name should not be empty")
    private String name;
}

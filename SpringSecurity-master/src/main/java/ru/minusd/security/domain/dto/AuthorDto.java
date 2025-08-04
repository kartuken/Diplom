package ru.minusd.security.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AuthorDto {
    @Schema(description = "Author", example = "F.M.Dostoevsky")
    @Size(min = 1, max = 50, message = "Author contains between 1 and 50")
    @NotBlank(message = "author should not be empty")
    private String name;
}

package ru.minusd.security.domain.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PublisherDto {
    @Schema(description = "name publisher", example = "Ixmo")
    @Size(min = 3, max = 50, message = "Publisher contains between 3 and 50")
    @NotBlank(message = "publisher should not be empty")
    private String name;
}

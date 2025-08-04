package ru.minusd.security.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookWithIdDto {
    private Long id;
    @Schema(description = "book name", example = "Crime and punishment")
    @Size(min = 1, max = 50, message = "book name contains between 5 and 50")
    @NotBlank(message = "book name should not be empty")
    private String name;
    @Schema(description = "author", example = "F.M. Dostoevsky")
    @Size(min = 1, max = 50, message = "author  contains between 5 and 50")
    @NotBlank(message = "author should not be empty")
    private String author;
    @Schema(description = "publisher", example = "Ixmo")
    @Size(min = 1, max = 50, message = "publisher  contains between 5 and 50")
    @NotBlank(message = "publisher should not be empty")
    private String publisher;
    @Schema(description = "amount of book", example = "3")
    @NotBlank(message = "amount should not be empty")
    private Integer amount;
    @Schema(description = "price of book", example = "3")
    @NotBlank(message = "price should not be empty")
    private Integer price;
    @Schema(description = "date of creation", example = "12.08.2003")
    @NotBlank(message = "date should not be empty")
    private String dateOfCreation;
    @Schema(description = "name genre", example = "Drama")
    @Size(min = 3, max = 255, message = "Drama contains between 3 and 50")
    @NotBlank(message = "name should not be empty")
    private String genre;
}

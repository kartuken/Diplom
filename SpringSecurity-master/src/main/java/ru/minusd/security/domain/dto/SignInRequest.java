package ru.minusd.security.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Запрос на аутентификацию")
public class SignInRequest {

    @Size(min = 5, max = 50, message = "Username contains between 5 and 50")
    @NotBlank(message = "Username should not be empty")
    private String username;

    @Schema(description = "Пароль", example = "my_1secret1_password")
    @Size(min = 8, max = 255, message = "Password contains between 8 and 255")
    @NotBlank(message = "Password should not be empty")
    private String password;
}
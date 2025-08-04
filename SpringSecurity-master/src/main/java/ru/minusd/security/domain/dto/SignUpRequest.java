package ru.minusd.security.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "sign up request")
public class SignUpRequest {

    @Size(min = 5, max = 50, message = "Username contains between 5 and 50")
    @NotBlank(message = "Username should not be empty")
    private String username;

    @Schema(description = "email address", example = "jondoe@gmail.com")
    @Size(min = 5, max = 50, message = "email contains between 5 and 50")
    @NotBlank(message = "email should not be empty")
    @Email(message = "Email valid format is user@example.com")
    private String email;

    @Schema(description = "Password", example = "my_1secret1_password")
    @Size(max = 255, message = "maximum password length 255")
    private String password;
}
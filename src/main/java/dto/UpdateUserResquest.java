package dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UpdateUserResquest(
        @NotBlank String name,
        @Email @NotBlank String email
) {}
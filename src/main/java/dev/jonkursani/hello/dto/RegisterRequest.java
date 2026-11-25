package dev.jonkursani.hello.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Shkruani emrin")
        @Size(min = 3, max = 20, message = "Emri: {min} deri {max} shkronja")
        String username,

        @Size(min = 8, max = 64, message = "Fjalëkalimi: {min} deri {max} shenja")
        String password) {
}
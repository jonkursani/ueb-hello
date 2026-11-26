package dev.jonkursani.hello.dto;

import dev.jonkursani.hello.validation.NotFutureYear;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

// Cka hyn brenda: pa id, autori vetem si numer
public record QuoteRequest(
        @NotBlank(message = "Thënia është e detyrueshme")
        @Size(min = 5, max = 300, message = "Thënia: {min} deri {max} shenja")
        String text,

        @NotNull(message = "Autori është i detyrueshëm")
        Long authorId,

        Set<Long> tagIds,

        @Min(value = 0, message = "Viti nuk mund të jetë negativ")
        @NotFutureYear
        Integer year) {
}

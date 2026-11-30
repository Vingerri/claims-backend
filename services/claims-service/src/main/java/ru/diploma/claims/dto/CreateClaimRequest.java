package ru.diploma.claims.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateClaimRequest(
        @NotBlank @Size(max = 160) String title,
        @NotBlank String category,
        @Min(1) long amount,
        @NotBlank @Size(max = 120) String customer,
        @NotBlank @Size(max = 3000) String description) {
}

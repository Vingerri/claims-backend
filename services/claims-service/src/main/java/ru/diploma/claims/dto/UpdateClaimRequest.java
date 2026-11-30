package ru.diploma.claims.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateClaimRequest(
        @NotBlank @Size(max = 160) String title,
        @NotBlank String category,
        @jakarta.validation.constraints.Min(1) long amount,
        @NotBlank @Size(max = 120) String customer,
        @NotBlank @Size(max = 3000) String description) {
}

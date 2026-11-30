package ru.diploma.notifications.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateNotificationRequest(
        @NotBlank @Size(max = 80) String claimId,
        @NotBlank @Size(max = 160) String message) {
}

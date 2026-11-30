package ru.diploma.notifications.dto;

import java.time.Instant;
import java.util.UUID;

import ru.diploma.notifications.model.Notification;

public record NotificationResponse(UUID id, String claimId, String message, Instant createdAt, boolean read) {
    public static NotificationResponse from(Notification notification) {
        return new NotificationResponse(notification.id, notification.claimId, notification.message, notification.createdAt, notification.read);
    }
}

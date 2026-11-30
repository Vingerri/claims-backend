package ru.diploma.notifications.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import ru.diploma.notifications.dto.CreateNotificationRequest;
import ru.diploma.notifications.dto.NotificationResponse;
import ru.diploma.notifications.model.Notification;
import ru.diploma.notifications.repository.NotificationRepository;

@ApplicationScoped
public class NotificationService {
    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public List<NotificationResponse> list() {
        return repository.newestFirst().stream().map(NotificationResponse::from).toList();
    }

    @Transactional
    public NotificationResponse create(CreateNotificationRequest request) {
        Notification notification = new Notification();
        notification.id = UUID.randomUUID();
        notification.claimId = request.claimId();
        notification.message = request.message();
        notification.createdAt = Instant.now();
        notification.read = false;
        repository.persist(notification);
        return NotificationResponse.from(notification);
    }

    @Transactional
    public NotificationResponse markRead(UUID id) {
        Notification notification = repository.findByIdOptional(id).orElseThrow(NotFoundException::new);
        notification.read = true;
        return NotificationResponse.from(notification);
    }

    @Transactional
    public void markAllRead() {
        repository.update("read = true where read = false");
    }
}

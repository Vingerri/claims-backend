package ru.diploma.notifications.model;

import java.time.Instant;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "notifications")
public class Notification extends PanacheEntityBase {
    @Id
    public UUID id;

    @Column(nullable = false, length = 80)
    public String claimId;

    @Column(nullable = false, length = 160)
    public String message;

    @Column(nullable = false)
    public Instant createdAt;

    @Column(nullable = false)
    public boolean read;
}

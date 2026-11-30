package ru.diploma.claims.model;

import java.time.LocalDate;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "claims")
public class Claim extends PanacheEntityBase {
    @Id
    public UUID id;

    @Column(nullable = false, unique = true, length = 40)
    public String number;

    @Column(nullable = false, length = 160)
    public String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    public ClaimCategory category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    public ClaimStatus status;

    @Column(nullable = false)
    public long amount;

    @Column(nullable = false)
    public LocalDate createdAt;

    @Column(nullable = false, length = 120)
    public String customer;

    @Column(nullable = false, length = 3000)
    public String description;

    @Column(nullable = false, length = 120)
    public String assignedTo;

    @Column(nullable = false, length = 30)
    public String priority;
}

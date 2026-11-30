package ru.diploma.claims.dto;

import ru.diploma.claims.model.Claim;

import java.time.LocalDate;
import java.util.UUID;

public record ClaimResponse(
        UUID id,
        String number,
        String title,
        String category,
        String status,
        long amount,
        LocalDate createdAt,
        String customer,
        String description,
        String assignedTo,
        String priority) {
    public static ClaimResponse from(Claim claim) {
        return new ClaimResponse(
                claim.id,
                claim.number,
                claim.title,
                claim.category.label(),
                claim.status.name().toLowerCase(),
                claim.amount,
                claim.createdAt,
                claim.customer,
                claim.description,
                claim.assignedTo,
                claim.priority);
    }
}

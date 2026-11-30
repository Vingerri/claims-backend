package ru.diploma.claims.service;

import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import ru.diploma.claims.client.NotificationsClient;
import ru.diploma.claims.dto.AssignmentRequest;
import ru.diploma.claims.dto.ClaimResponse;
import ru.diploma.claims.dto.CreateClaimRequest;
import ru.diploma.claims.dto.UpdateClaimRequest;
import ru.diploma.claims.dto.UpdateStatusRequest;
import ru.diploma.claims.model.Claim;
import ru.diploma.claims.model.ClaimCategory;
import ru.diploma.claims.model.ClaimStatus;
import ru.diploma.claims.repository.ClaimRepository;

@ApplicationScoped
public class ClaimService {
    private final ClaimRepository repository;
    @Inject @RestClient NotificationsClient notifications;

    public ClaimService(ClaimRepository repository) {
        this.repository = repository;
    }

    public List<ClaimResponse> list(String query, String category, String status, Integer page, Integer size) {
        return repository.listNewestFirst(query, category, status, page == null ? 0 : page, size == null ? 100 : size)
                .stream().map(ClaimResponse::from).toList();
    }

    public ClaimResponse get(UUID id) {
        return ClaimResponse.from(requireClaim(id));
    }

    @Transactional
    public ClaimResponse create(CreateClaimRequest request) {
        Claim claim = new Claim();
        claim.id = UUID.randomUUID();
        claim.number = "CL-%d-%s".formatted(Year.now().getValue(), DateTimeFormatter.ofPattern("MMddHHmmssSSS").format(java.time.LocalDateTime.now()));
        claim.title = request.title().trim();
        claim.category = category(request.category());
        claim.status = ClaimStatus.NEW;
        claim.amount = request.amount();
        claim.createdAt = LocalDate.now();
        claim.customer = request.customer().trim();
        claim.description = request.description().trim();
        claim.assignedTo = "Не назначен";
        claim.priority = "Обычный";
        repository.persist(claim);
        notify(claim.id, "Создано обращение " + claim.number);
        return ClaimResponse.from(claim);
    }

    @Transactional
    public ClaimResponse update(UUID id, UpdateClaimRequest request) {
        Claim claim = requireClaim(id);
        claim.title = request.title().trim();
        claim.category = category(request.category());
        claim.amount = request.amount();
        claim.customer = request.customer().trim();
        claim.description = request.description().trim();
        return ClaimResponse.from(claim);
    }

    @Transactional
    public ClaimResponse updateStatus(UUID id, UpdateStatusRequest request) {
        Claim claim = requireClaim(id);
        try {
            claim.status = ClaimStatus.valueOf(request.status().trim().toUpperCase());
        } catch (IllegalArgumentException exception) {
            throw new BadRequestException("Неизвестный статус обращения");
        }
        notify(claim.id, "Статус обращения " + claim.number + ": " + claim.status.label());
        return ClaimResponse.from(claim);
    }

    @Transactional
    public ClaimResponse assign(UUID id, AssignmentRequest request) {
        Claim claim = requireClaim(id);
        claim.assignedTo = request.assignedTo().trim();
        return ClaimResponse.from(claim);
    }

    @Transactional
    public void delete(UUID id) {
        if (!repository.deleteById(id)) throw new NotFoundException();
    }

    private Claim requireClaim(UUID id) {
        return repository.findByIdOptional(id).orElseThrow(NotFoundException::new);
    }

    private ClaimCategory category(String value) {
        try {
            return ClaimCategory.fromLabel(value.trim());
        } catch (IllegalArgumentException exception) {
            throw new BadRequestException(exception.getMessage());
        }
    }

    private void notify(UUID claimId, String message) {
        try {
            notifications.create(Map.of("claimId", claimId.toString(), "message", message));
        } catch (Exception ignored) {
            // Notification failure must not roll back claim operations.
        }
    }
}

package ru.diploma.claims.service;

import ru.diploma.claims.dto.ClaimResponse;
import ru.diploma.claims.dto.CreateClaimRequest;
import ru.diploma.claims.dto.UpdateStatusRequest;
import ru.diploma.claims.model.Claim;
import ru.diploma.claims.model.ClaimCategory;
import ru.diploma.claims.model.ClaimStatus;
import ru.diploma.claims.repository.ClaimRepository;

import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

@ApplicationScoped
public class ClaimService {
    private final ClaimRepository repository;

    public ClaimService(ClaimRepository repository) {
        this.repository = repository;
    }

    public List<ClaimResponse> list() {
        return repository.listNewestFirst().stream().map(ClaimResponse::from).toList();
    }

    public ClaimResponse get(UUID id) {
        return ClaimResponse.from(repository.findByIdOptional(id).orElseThrow(NotFoundException::new));
    }

    @Transactional
    public ClaimResponse create(CreateClaimRequest request) {
        Claim claim = new Claim();
        claim.id = UUID.randomUUID();
        claim.number = "CL-%d-%s".formatted(Year.now().getValue(), DateTimeFormatter.ofPattern("MMddHHmmss").format(java.time.LocalDateTime.now()));
        claim.title = request.title().trim();
        try {
            claim.category = ClaimCategory.fromLabel(request.category().trim());
        } catch (IllegalArgumentException exception) {
            throw new BadRequestException(exception.getMessage());
        }
        claim.status = ClaimStatus.NEW;
        claim.amount = request.amount();
        claim.createdAt = LocalDate.now();
        claim.customer = request.customer().trim();
        claim.description = request.description().trim();
        claim.assignedTo = "Не назначен";
        claim.priority = "Обычный";
        repository.persist(claim);
        return ClaimResponse.from(claim);
    }

    @Transactional
    public ClaimResponse updateStatus(UUID id, UpdateStatusRequest request) {
        Claim claim = repository.findByIdOptional(id).orElseThrow(NotFoundException::new);
        try {
            claim.status = ClaimStatus.valueOf(request.status().trim().toUpperCase());
        } catch (IllegalArgumentException exception) {
            throw new BadRequestException("Неизвестный статус обращения");
        }
        return ClaimResponse.from(claim);
    }
}

package ru.diploma.claims.config;

import ru.diploma.claims.model.Claim;
import ru.diploma.claims.model.ClaimCategory;
import ru.diploma.claims.model.ClaimStatus;
import ru.diploma.claims.repository.ClaimRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.transaction.Transactional;
import io.quarkus.runtime.StartupEvent;

@ApplicationScoped
public class DemoData {
    private final ClaimRepository repository;

    public DemoData(ClaimRepository repository) {
        this.repository = repository;
    }

    @Transactional
    void onStart(@Observes StartupEvent event) {
        if (repository.count() > 0) return;
        List<Claim> claims = List.of(
                claim("CL-2026-0842", "Повреждение автомобиля", ClaimCategory.AUTO, ClaimStatus.REVIEW, 185000, LocalDate.of(2026, 11, 8), "Александр Петров", "Повреждение переднего бампера и правого крыла после ДТП на парковке. Документы приложены.", "Мария Иванова", "Высокий"),
                claim("CL-2026-0841", "Залив квартиры", ClaimCategory.PROPERTY, ClaimStatus.NEW, 92000, LocalDate.of(2026, 11, 8), "Елена Смирнова", "Залив кухни из квартиры выше. Требуется оценка ущерба.", "Не назначен", "Обычный"),
                claim("CL-2026-0839", "Расходы на лечение", ClaimCategory.HEALTH, ClaimStatus.APPROVED, 34700, LocalDate.of(2026, 11, 7), "Дмитрий Волков", "Возмещение расходов на лечение согласно договору страхования.", "Олег Соколов", "Обычный"),
                claim("CL-2026-0837", "Повреждение лобового стекла", ClaimCategory.AUTO, ClaimStatus.REVIEW, 56000, LocalDate.of(2026, 11, 6), "Наталья Орлова", "Трещина на лобовом стекле после попадания камня на трассе.", "Мария Иванова", "Обычный"),
                claim("CL-2026-0834", "Кража личных вещей", ClaimCategory.PROPERTY, ClaimStatus.REJECTED, 44000, LocalDate.of(2026, 11, 5), "Игорь Морозов", "Заявление о хищении личных вещей. Не предоставлен полный комплект документов.", "Олег Соколов", "Обычный"),
                claim("CL-2026-0831", "Повреждение автомобиля", ClaimCategory.AUTO, ClaimStatus.NEW, 215000, LocalDate.of(2026, 11, 4), "Анна Кузнецова", "Повреждение двери и зеркала автомобиля. Ожидается осмотр.", "Не назначен", "Высокий")
        );
        repository.persist(claims);
    }

    private Claim claim(String number, String title, ClaimCategory category, ClaimStatus status, long amount, LocalDate createdAt, String customer, String description, String assignedTo, String priority) {
        Claim claim = new Claim();
        claim.id = UUID.randomUUID();
        claim.number = number;
        claim.title = title;
        claim.category = category;
        claim.status = status;
        claim.amount = amount;
        claim.createdAt = createdAt;
        claim.customer = customer;
        claim.description = description;
        claim.assignedTo = assignedTo;
        claim.priority = priority;
        return claim;
    }
}

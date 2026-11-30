package ru.diploma.claims.repository;

import ru.diploma.claims.model.Claim;
import ru.diploma.claims.model.ClaimCategory;
import ru.diploma.claims.model.ClaimStatus;

import java.util.List;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClaimRepository implements PanacheRepositoryBase<Claim, UUID> {
    public List<Claim> listNewestFirst(String query, String category, String status, int page, int size) {
        StringBuilder filter = new StringBuilder("1 = 1");
        java.util.Map<String, Object> parameters = new java.util.HashMap<>();
        if (query != null && !query.isBlank()) {
            filter.append(" and (lower(number) like :query or lower(title) like :query or lower(customer) like :query)");
            parameters.put("query", "%" + query.trim().toLowerCase() + "%");
        }
        if (category != null && !category.isBlank()) {
            filter.append(" and category = :category");
            parameters.put("category", ClaimCategory.fromLabel(category));
        }
        if (status != null && !status.isBlank()) {
            filter.append(" and status = :status");
            parameters.put("status", ClaimStatus.valueOf(status.trim().toUpperCase()));
        }
        return find(filter + " order by createdAt desc, number desc", parameters)
                .page(Math.max(0, page), Math.min(Math.max(1, size), 100)).list();
    }
}

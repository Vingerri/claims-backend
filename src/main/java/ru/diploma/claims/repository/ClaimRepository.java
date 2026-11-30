package ru.diploma.claims.repository;

import ru.diploma.claims.model.Claim;

import java.util.List;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClaimRepository implements PanacheRepositoryBase<Claim, UUID> {
    public List<Claim> listNewestFirst() {
        return list("order by createdAt desc, number desc");
    }
}

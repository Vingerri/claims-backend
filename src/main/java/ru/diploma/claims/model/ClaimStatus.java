package ru.diploma.claims.model;

public enum ClaimStatus {
    NEW("Новые"),
    REVIEW("На проверке"),
    APPROVED("Одобрено"),
    REJECTED("Отклонено");

    private final String label;

    ClaimStatus(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}

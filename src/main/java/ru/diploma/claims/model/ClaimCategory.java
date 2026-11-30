package ru.diploma.claims.model;

public enum ClaimCategory {
    AUTO("Авто"),
    PROPERTY("Имущество"),
    HEALTH("Здоровье");

    private final String label;

    ClaimCategory(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public static ClaimCategory fromLabel(String value) {
        for (ClaimCategory category : values()) {
            if (category.label.equalsIgnoreCase(value) || category.name().equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Неизвестная категория обращения");
    }
}

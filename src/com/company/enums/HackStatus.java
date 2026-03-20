package com.company.enums;

public enum HackStatus {
    NOT_STARTED("Не начато"),
    TRIED_BEFORE("Уже пробовал"),
    SUCCESS("Взломано");

    private final String description;

    HackStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

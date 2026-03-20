package com.company.enums;

public enum DemandStatus {
    NEVER("никогда"),
    FAILED_ONCE("однажды"),
    FAILED_TWICE("было");

    private final String description;

    DemandStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
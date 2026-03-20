package com.company.enums;

public enum JailStatus{
    FREE("im freeeeeee"),
    IM_IN_JAIL("мне жопа");

    private final String description;

    JailStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
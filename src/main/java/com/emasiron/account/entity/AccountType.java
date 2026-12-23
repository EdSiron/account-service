package com.emasiron.account.entity;

import java.util.Arrays;

public enum AccountType {
    SAVINGS("S", "Savings"),
    CHECKING("C", "Checking");

    private final String code;
    private final String label;

    AccountType(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public static AccountType fromCode(String code) {
        return Arrays.stream(values())
                .filter(type -> type.code.equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown account type: " + code));
    }
}
package com.emasiron.account.entity;

public enum AccountType {
    SAVINGS("S"),
    CHECKING("C");

    private final String code;

    AccountType(String code) {
        this.code = code;
    }

    public String getCode(){
        return code;
    }
}

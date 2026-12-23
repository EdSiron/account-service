package com.emasiron.account.dto;

public class TransactionResponse {
    private final int transactionStatusCode;
    private final String transactionStatusDescription;

    public TransactionResponse(int code, String description) {
        this.transactionStatusCode = code;
        this.transactionStatusDescription = description;
    }

    public int getTransactionStatusCode() {
        return transactionStatusCode;
    }

    public String getTransactionStatusDescription() {
        return transactionStatusDescription;
    }
}
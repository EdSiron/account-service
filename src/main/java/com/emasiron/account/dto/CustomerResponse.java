package com.emasiron.account.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

@JsonPropertyOrder({
        "customerNumber", "customerName", "customerMobile", "customerEmail",
        "address1", "address2", "savings",
        "transactionStatusCode", "transactionStatusDescription"
})
public class CustomerResponse extends TransactionResponse {
    private final String customerNumber;
    private final String customerName;
    private final String customerMobile;
    private final String customerEmail;
    private final String address1;
    private final String address2;
    private final List<AccountResponse> savings;

    public CustomerResponse(String customerNumber, String customerName, String customerMobile,
                            String customerEmail, String address1, String address2,
                            List<AccountResponse> savings, int code, String description) {
        super(code, description);
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.customerMobile = customerMobile;
        this.customerEmail = customerEmail;
        this.address1 = address1;
        this.address2 = address2;
        this.savings = savings;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getAddress1() {
        return address1;
    }

    public String getAddress2() {
        return address2;
    }

    public List<AccountResponse> getSavings() {
        return savings;
    }
}
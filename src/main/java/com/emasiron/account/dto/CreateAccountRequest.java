package com.emasiron.account.dto;

import javax.validation.constraints.*;

public class CreateAccountRequest {

    @NotBlank(message = "Name is required field")
    @Size(max = 50, message = "Name must not exceed 50 characters")
    private String customerName;

    @NotBlank(message = "Mobile is required field")
    @Size(max = 20, message = "Mobile must not exceed 20 characters")
    private String customerMobile;

    @NotBlank(message = "Email is required field")
    @Email(message = "Email is invalid")
    @Size(max = 50, message = "Email must not exceed 50 characters")
    private String customerEmail;

    @NotBlank(message = "Address 1 is required field")
    @Size(max = 100, message = "Address 1 must not exceed 100 characters")
    private String address1;

    @Size(max = 100, message = "Address 2 must not exceed 100 characters")
    private String address2;

    @NotBlank(message = "Account type is required field")
    @Pattern(regexp = "S|C", message = "Account type must be S or C")
    private String accountType;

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

    public String getAccountType() {
        return accountType;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
package com.emasiron.account.controller;

import com.emasiron.account.dto.CreateAccountRequest;
import com.emasiron.account.dto.CreateAccountResponse;
import com.emasiron.account.dto.CustomerResponse;
import com.emasiron.account.service.AccountService;
import javax.validation.Valid;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<CreateAccountResponse> createAccount(
            @Valid @RequestBody CreateAccountRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountService.createAccount(request));
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<CustomerResponse> getAccount(@PathVariable Long customerNumber) {
        return ResponseEntity.status(HttpStatus.FOUND)
                .body(accountService.getCustomer(customerNumber));
    }
}
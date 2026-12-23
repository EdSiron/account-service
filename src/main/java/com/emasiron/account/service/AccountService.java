package com.emasiron.account.service;

import com.emasiron.account.dto.*;

public interface AccountService {
    CreateAccountResponse createAccount(CreateAccountRequest request);

    CustomerResponse getCustomer(Long customerNumber);
}
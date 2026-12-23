package com.emasiron.account.service.impl;

import com.emasiron.account.dto.AccountResponse;
import com.emasiron.account.dto.CustomerResponse;
import com.emasiron.account.entity.Account;
import com.emasiron.account.entity.AccountType;
import com.emasiron.account.exception.CustomerNotFoundException;
import com.emasiron.account.service.AccountService;
import com.emasiron.account.dto.CreateAccountRequest;
import com.emasiron.account.dto.CreateAccountResponse;
import com.emasiron.account.entity.Customer;
import com.emasiron.account.repository.CustomerRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService{

    private final CustomerRepository customerRepository;

    public AccountServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    public CreateAccountResponse createAccount(CreateAccountRequest request) {
        Customer customer = new Customer();
        customer.setCustomerName(request.getCustomerName());
        customer.setCustomerMobile(request.getCustomerMobile());
        customer.setCustomerEmail(request.getCustomerEmail());
        customer.setAddress1(request.getAddress1());
        customer.setAddress2(request.getAddress2());

        Account account = new Account();
        account.setAccountType(AccountType.fromCode(request.getAccountType()));
        account.setAvailableBalance(new BigDecimal("500.00"));
        customer.addAccount(account);

        Customer saved = customerRepository.save(customer);

        return new CreateAccountResponse(saved.getCustomerNumber(),
                HttpStatus.CREATED.value(), "Customer account created");
    }

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getCustomer(Long customerNumber) {
        Customer customer = customerRepository.findByCustomerNumber(customerNumber)
                .orElseThrow(CustomerNotFoundException::new);

        List<AccountResponse> savings = customer.getAccounts().stream()
                .map(this::toAccountResponse)
                .collect(Collectors.toList());

        return new CustomerResponse(String.valueOf(customer.getCustomerNumber()),
                customer.getCustomerName(), customer.getCustomerMobile(),
                customer.getCustomerEmail(), customer.getAddress1(), customer.getAddress2(),
                savings, HttpStatus.FOUND.value(), "Customer Account found");
    }

    private AccountResponse toAccountResponse(Account account) {
        return new AccountResponse(account.getAccountNumber(),
                account.getAccountType().getLabel(),
                account.getAvailableBalance());
    }
}

package com.emasiron.account.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.emasiron.account.dto.*;
import com.emasiron.account.entity.*;
import com.emasiron.account.exception.CustomerNotFoundException;
import com.emasiron.account.repository.CustomerRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    @Mock
    private CustomerRepository repository;

    @InjectMocks
    private AccountServiceImpl service;

    @Test
    void createAccountSavesAccountWithInitialBalance() {
        CreateAccountRequest request = new CreateAccountRequest();
        request.setCustomerName("Test");
        request.setAccountType("S");
        when(repository.save(any(Customer.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CreateAccountResponse response = service.createAccount(request);

        ArgumentCaptor<Customer> captor = ArgumentCaptor.forClass(Customer.class);
        verify(repository).save(captor.capture());
        Account account = captor.getValue().getAccounts().get(0);

        assertEquals(201, response.getTransactionStatusCode());
        assertEquals(AccountType.SAVINGS, account.getAccountType());
        assertEquals(new BigDecimal("500.00"), account.getAvailableBalance());
    }

    @Test
    void getCustomerReturnsDetails() {
        Customer customer = new Customer();
        customer.setCustomerName("Test");
        when(repository.findByCustomerNumber(1L)).thenReturn(Optional.of(customer));

        CustomerResponse response = service.getCustomer(1L);

        assertEquals("Test", response.getCustomerName());
        assertEquals(302, response.getTransactionStatusCode());
    }

    @Test
    void getCustomerThrowsWhenNotFound() {
        when(repository.findByCustomerNumber(1L)).thenReturn(Optional.empty());

        assertThrows(CustomerNotFoundException.class, () -> service.getCustomer(1L));
    }
}
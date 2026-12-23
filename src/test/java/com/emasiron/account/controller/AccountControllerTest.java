package com.emasiron.account.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.emasiron.account.exception.CustomerNotFoundException;
import com.emasiron.account.service.AccountService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccountService accountService;

    @Test
    void blankEmailReturns400() throws Exception {
        String body = "{\"customerName\":\"Test\",\"customerMobile\":\"09081234567\","
                + "\"customerEmail\":\"\",\"address1\":\"test\",\"accountType\":\"S\"}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Email is required field"));
    }

    @Test
    void unknownCustomerReturns401() throws Exception {
        when(accountService.getCustomer(1L)).thenThrow(new CustomerNotFoundException());

        mockMvc.perform(get("/api/v1/account/1"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Customer not found"));
    }
}
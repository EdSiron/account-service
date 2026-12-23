package com.emasiron.account.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.emasiron.account.entity.Account;
import com.emasiron.account.entity.AccountType;
import com.emasiron.account.entity.Customer;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findsCustomerWithAccounts() {
        Customer customer = new Customer();
        customer.setCustomerName("Test");
        customer.setCustomerMobile("09081234567");
        customer.setCustomerEmail("test@example.com");
        customer.setAddress1("Test address");

        Account account = new Account();
        account.setAccountType(AccountType.SAVINGS);
        account.setAvailableBalance(new BigDecimal("500.00"));
        customer.addAccount(account);

        Long number = customerRepository.save(customer).getCustomerNumber();
        entityManager.flush();
        entityManager.clear();

        Customer found = customerRepository.findByCustomerNumber(number).orElseThrow(AssertionError::new);

        assertEquals(1, found.getAccounts().size());
        assertEquals(AccountType.SAVINGS, found.getAccounts().get(0).getAccountType());
    }
}
package com.emasiron.account.repository;

import com.emasiron.account.entity.Customer;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @EntityGraph(attributePaths = "accounts")
    Optional<Customer> findByCustomerNumber(Long customerNumber);
}
package com.fintech.customer.application.port.out;

import com.fintech.customer.domain.model.Customer;

import java.util.Optional;

public interface CustomerRepositoryPort {
    Customer save(Customer customer);

    Optional<Customer> findById(Long id);

    boolean existsByDocument(String document);

    boolean existsByEmail(String email);
}

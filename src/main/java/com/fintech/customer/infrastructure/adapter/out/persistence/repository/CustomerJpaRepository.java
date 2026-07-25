package com.fintech.customer.infrastructure.adapter.out.persistence.repository;

import com.fintech.customer.infrastructure.adapter.out.persistence.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, Long> {

    boolean existsByDocument(String document);
    boolean existsByEmail(String email);
}

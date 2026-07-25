package com.fintech.customer.infrastructure.adapter.out.persistence;

import com.fintech.customer.application.port.out.CustomerRepositoryPort;
import com.fintech.customer.domain.model.Customer;
import com.fintech.customer.infrastructure.adapter.out.persistence.entity.CustomerEntity;
import com.fintech.customer.infrastructure.adapter.out.persistence.mapper.CustomerPersistenceMapper;
import com.fintech.customer.infrastructure.adapter.out.persistence.repository.CustomerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CustomerPersistenceAdapter implements CustomerRepositoryPort {

    private final CustomerJpaRepository repository;
    private final CustomerPersistenceMapper mapper;

    @Override
    public Customer save(Customer customer) {
        CustomerEntity entity = mapper.toEntity(customer);
        CustomerEntity savedEntity = repository.save(entity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByDocument(String document) {
        return repository.existsByDocument(document);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}

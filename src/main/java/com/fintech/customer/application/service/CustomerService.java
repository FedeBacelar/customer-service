package com.fintech.customer.application.service;

import com.fintech.customer.application.command.RegisterCustomerCommand;
import com.fintech.customer.application.command.UpdateCustomerCommand;
import com.fintech.customer.application.mapper.CustomerViewMapper;
import com.fintech.customer.application.port.in.GetCustomerProductsUseCase;
import com.fintech.customer.application.port.in.GetCustomerUseCase;
import com.fintech.customer.application.port.in.RegisterCustomerUseCase;
import com.fintech.customer.application.port.in.UpdateCustomerUseCase;
import com.fintech.customer.application.port.out.CustomerRepositoryPort;
import com.fintech.customer.application.port.out.ProductClientPort;
import com.fintech.customer.application.view.CustomerProductView;
import com.fintech.customer.application.view.CustomerView;
import com.fintech.customer.domain.exception.CustomerDocumentAlreadyExistsException;
import com.fintech.customer.domain.exception.CustomerEmailAlreadyExistsException;
import com.fintech.customer.domain.exception.CustomerNotFoundException;
import com.fintech.customer.domain.model.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService implements
        GetCustomerProductsUseCase,
        GetCustomerUseCase,
        RegisterCustomerUseCase,
        UpdateCustomerUseCase {

    private final CustomerRepositoryPort customerRepository;
    private final ProductClientPort productClient;
    private final CustomerViewMapper viewMapper;

    @Override
    public List<CustomerProductView> getProductsByCustomerId(Long customerId) {

        findCustomerById(customerId);

        return productClient.getByCustomerId(customerId);
    }

    @Override
    public CustomerView getById(Long id) {

        Customer customer = findCustomerById(id);

        return viewMapper.toView(customer);
    }

    @Override
    public CustomerView register(RegisterCustomerCommand command) {
        validateDocumentAvailability(command.document());
        validateEmailAvailability(command.email());

        Customer customer = new Customer(
                null,
                command.document(),
                command.firstName(),
                command.lastName(),
                command.email(),
                command.phone()
        );

        Customer savedCustomer = customerRepository.save(customer);

        return viewMapper.toView(savedCustomer);
    }

    @Override
    public CustomerView update(Long id, UpdateCustomerCommand command) {

        Customer currentCustomer = findCustomerById(id);

        //Si cambia email, volvemos a validar duplicidad
        if(!currentCustomer.email().equalsIgnoreCase(command.email())){
            validateEmailAvailability(command.email());
        }

        Customer updatedCustomer = currentCustomer.updateProfile(
                command.firstName(),
                command.lastName(),
                command.email(),
                command.phone()
        );

        Customer savedCustomer = customerRepository.save(updatedCustomer);

        return viewMapper.toView(savedCustomer);
    }


    private Customer findCustomerById(Long id){
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    private void validateDocumentAvailability(String document){
        if(customerRepository.existsByDocument(document)){
            throw new CustomerDocumentAlreadyExistsException(document);
        }

    }

    private void validateEmailAvailability(String email){
        if(customerRepository.existsByEmail(email)){
            throw new CustomerEmailAlreadyExistsException(email);
        }
    }
}

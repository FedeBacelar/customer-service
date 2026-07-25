package com.fintech.customer.domain.exception;

public class CustomerEmailAlreadyExistsException extends RuntimeException {
    public CustomerEmailAlreadyExistsException(String email) {
        super("Customer already exists with email: " + email);
    }
}

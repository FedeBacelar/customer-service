package com.fintech.customer.domain.exception;

public class CustomerDocumentAlreadyExistsException extends RuntimeException {
    public CustomerDocumentAlreadyExistsException(String document) {
        super("Customer already exists with document: " + document);
    }
}

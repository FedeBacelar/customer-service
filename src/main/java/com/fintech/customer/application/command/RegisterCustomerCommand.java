package com.fintech.customer.application.command;

public record RegisterCustomerCommand(
        String document,
        String firstName,
        String lastName,
        String email,
        String phone
) {
}

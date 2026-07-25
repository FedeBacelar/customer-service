package com.fintech.customer.application.command;

public record UpdateCustomerCommand(
        String firstName,
        String lastName,
        String email,
        String phone
) {
}

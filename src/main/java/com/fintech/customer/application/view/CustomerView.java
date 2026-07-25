package com.fintech.customer.application.view;

public record CustomerView(
        Long id,
        String document,
        String firstName,
        String lastName,
        String email,
        String phone
) {}

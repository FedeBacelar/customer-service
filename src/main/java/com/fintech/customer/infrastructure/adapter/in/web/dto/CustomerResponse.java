package com.fintech.customer.infrastructure.adapter.in.web.dto;

public record CustomerResponse(
        Long id,
        String document,
        String firstName,
        String lastName,
        String email,
        String phone
) {
}

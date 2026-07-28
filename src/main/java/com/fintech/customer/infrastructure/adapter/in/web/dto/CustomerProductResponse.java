package com.fintech.customer.infrastructure.adapter.in.web.dto;

public record CustomerProductResponse(
        Long id,
        Long customerId,
        String type,
        String status
) {
}
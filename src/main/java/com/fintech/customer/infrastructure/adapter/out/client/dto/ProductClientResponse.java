package com.fintech.customer.infrastructure.adapter.out.client.dto;

public record ProductClientResponse(
        Long id,
        Long customerId,
        String type,
        String status
) {
}
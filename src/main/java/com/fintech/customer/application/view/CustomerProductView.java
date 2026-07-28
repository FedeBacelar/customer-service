package com.fintech.customer.application.view;

public record CustomerProductView(
        Long id,
        Long customerId,
        String type,
        String status
) {
}

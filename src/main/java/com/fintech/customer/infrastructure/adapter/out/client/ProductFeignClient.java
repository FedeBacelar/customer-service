package com.fintech.customer.infrastructure.adapter.out.client;

import com.fintech.customer.infrastructure.adapter.out.client.dto.ProductClientResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductFeignClient {

    @GetMapping("/api/products/customer/{customerId}")
    List<ProductClientResponse> getByCustomerId(
            @PathVariable Long customerId
    );
}

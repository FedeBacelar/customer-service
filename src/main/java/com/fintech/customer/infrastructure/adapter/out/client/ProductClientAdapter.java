package com.fintech.customer.infrastructure.adapter.out.client;

import com.fintech.customer.application.exception.ProductServiceUnavailableException;
import com.fintech.customer.application.port.out.ProductClientPort;
import com.fintech.customer.application.view.CustomerProductView;
import com.fintech.customer.infrastructure.adapter.out.client.mapper.ProductClientMapper;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClientAdapter implements ProductClientPort {

    private final ProductFeignClient client;
    private final ProductClientMapper mapper;

    @Override
    public List<CustomerProductView> getByCustomerId(Long customerId) {
        try {
            return mapper.toViewList(
                    client.getByCustomerId(customerId)
            );
        } catch (FeignException exception) {
            throw new ProductServiceUnavailableException(exception);
        }
    }
}

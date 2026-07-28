package com.fintech.customer.application.port.in;

import com.fintech.customer.application.view.CustomerProductView;

import java.util.List;

public interface GetCustomerProductsUseCase {

    List<CustomerProductView> getProductsByCustomerId(Long customerId);

}

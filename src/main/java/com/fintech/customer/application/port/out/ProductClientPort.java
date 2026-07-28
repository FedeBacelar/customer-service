package com.fintech.customer.application.port.out;

import com.fintech.customer.application.view.CustomerProductView;

import java.util.List;

public interface ProductClientPort {

    List<CustomerProductView> getByCustomerId(Long customerId);

}

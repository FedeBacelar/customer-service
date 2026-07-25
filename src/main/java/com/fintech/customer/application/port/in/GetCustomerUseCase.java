package com.fintech.customer.application.port.in;

import com.fintech.customer.application.view.CustomerView;

public interface GetCustomerUseCase {

    CustomerView getById(Long id);

}

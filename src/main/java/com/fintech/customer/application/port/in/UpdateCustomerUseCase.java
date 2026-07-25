package com.fintech.customer.application.port.in;

import com.fintech.customer.application.command.UpdateCustomerCommand;
import com.fintech.customer.application.view.CustomerView;

public interface UpdateCustomerUseCase {

    CustomerView update(Long id, UpdateCustomerCommand command);

}

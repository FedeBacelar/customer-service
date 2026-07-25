package com.fintech.customer.application.port.in;

import com.fintech.customer.application.command.RegisterCustomerCommand;
import com.fintech.customer.application.view.CustomerView;

public interface RegisterCustomerUseCase {

    CustomerView register(RegisterCustomerCommand command);
}

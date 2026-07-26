package com.fintech.customer.infrastructure.adapter.in.web.mapper;

import com.fintech.customer.application.command.RegisterCustomerCommand;
import com.fintech.customer.application.command.UpdateCustomerCommand;
import com.fintech.customer.application.view.CustomerView;
import com.fintech.customer.infrastructure.adapter.in.web.dto.CustomerResponse;
import com.fintech.customer.infrastructure.adapter.in.web.dto.RegisterCustomerRequest;
import com.fintech.customer.infrastructure.adapter.in.web.dto.UpdateCustomerRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerWebMapper {
    RegisterCustomerCommand toCommand(RegisterCustomerRequest request);

    UpdateCustomerCommand toCommand(UpdateCustomerRequest request);

    CustomerResponse toResponse(CustomerView view);

}

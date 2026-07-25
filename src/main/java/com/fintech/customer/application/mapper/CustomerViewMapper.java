package com.fintech.customer.application.mapper;

import com.fintech.customer.application.view.CustomerView;
import com.fintech.customer.domain.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerViewMapper {
    CustomerView toView(Customer customer);
}

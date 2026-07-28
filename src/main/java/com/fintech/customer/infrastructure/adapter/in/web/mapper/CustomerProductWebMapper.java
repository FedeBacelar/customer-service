package com.fintech.customer.infrastructure.adapter.in.web.mapper;

import com.fintech.customer.application.view.CustomerProductView;
import com.fintech.customer.infrastructure.adapter.in.web.dto.CustomerProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CustomerProductWebMapper {

    List<CustomerProductResponse> toResponseList(List<CustomerProductView> views);

}

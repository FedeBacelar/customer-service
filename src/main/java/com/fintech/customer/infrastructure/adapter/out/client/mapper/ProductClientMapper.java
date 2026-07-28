package com.fintech.customer.infrastructure.adapter.out.client.mapper;


import com.fintech.customer.application.view.CustomerProductView;
import com.fintech.customer.infrastructure.adapter.out.client.dto.ProductClientResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductClientMapper {

    List<CustomerProductView> toViewList(List<ProductClientResponse> responses);

}

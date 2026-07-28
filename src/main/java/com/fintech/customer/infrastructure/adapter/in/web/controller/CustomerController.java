package com.fintech.customer.infrastructure.adapter.in.web.controller;

import com.fintech.customer.application.port.in.GetCustomerProductsUseCase;
import com.fintech.customer.application.port.in.GetCustomerUseCase;
import com.fintech.customer.application.port.in.RegisterCustomerUseCase;
import com.fintech.customer.application.port.in.UpdateCustomerUseCase;
import com.fintech.customer.application.view.CustomerProductView;
import com.fintech.customer.application.view.CustomerView;
import com.fintech.customer.infrastructure.adapter.in.web.dto.CustomerProductResponse;
import com.fintech.customer.infrastructure.adapter.in.web.dto.CustomerResponse;
import com.fintech.customer.infrastructure.adapter.in.web.dto.RegisterCustomerRequest;
import com.fintech.customer.infrastructure.adapter.in.web.dto.UpdateCustomerRequest;
import com.fintech.customer.infrastructure.adapter.in.web.mapper.CustomerProductWebMapper;
import com.fintech.customer.infrastructure.adapter.in.web.mapper.CustomerWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Tag(
        name = "Customers",
        description = "Operations for customer registration, retrieval and profile updates"
)
public class CustomerController {

    private final RegisterCustomerUseCase registerCustomerUseCase;
    private final GetCustomerUseCase getCustomerUseCase;
    private final UpdateCustomerUseCase updateCustomerUseCase;
    private final CustomerWebMapper mapper;
    private final GetCustomerProductsUseCase getCustomerProductsUseCase;
    private final CustomerProductWebMapper productMapper;

    @Operation(summary = "Get products associated with a customer")
    @GetMapping("/{id}/products")
    public ResponseEntity<List<CustomerProductResponse>> getProducts(
            @PathVariable Long id
    ) {
        List<CustomerProductView> views =
                getCustomerProductsUseCase.getProductsByCustomerId(id);

        return ResponseEntity.ok(
                productMapper.toResponseList(views)
        );
    }

    @Operation(summary = "Register a customer")
    @PostMapping
    public ResponseEntity<CustomerResponse> register(@Valid @RequestBody RegisterCustomerRequest request){

        CustomerView customerView = registerCustomerUseCase.register(mapper.toCommand(request));
        CustomerResponse response = mapper.toResponse(customerView);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);

    }

    @Operation(summary = "Get a customer by ID")
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getById(@PathVariable Long id){

        CustomerView customerView = getCustomerUseCase.getById(id);
        return ResponseEntity.ok(mapper.toResponse(customerView));

    }

    @Operation(summary = "Update a customer profile")
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> update(@PathVariable Long id, @Valid @RequestBody UpdateCustomerRequest request){

        CustomerView customerView = updateCustomerUseCase.update(id, mapper.toCommand(request));
        return ResponseEntity.ok(mapper.toResponse(customerView));

    }

}

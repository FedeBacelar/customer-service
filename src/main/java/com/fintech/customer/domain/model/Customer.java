package com.fintech.customer.domain.model;

public record Customer(
        Long id,
        String document,
        String firstName,
        String lastName,
        String email,
        String phone
) {

    //Solo permitimos cambiar datos especificos
    public Customer updateProfile(
            String firstName,
            String lastName,
            String email,
            String phone
    ){
        return new Customer(
                id,
                document,
                firstName,
                lastName,
                email,
                phone
        );
    }

}

package com.javarush.movie.dto.request;

public record CreateCustomerDto(
        Long storeId,
        String firstName,
        String lastName,
        String email,
        AddressDto address
) {
    public record AddressDto(
            String address,
            String address2,
            String district,
            Long cityId,
            String postalCode,
            String phone
    ) {}
}

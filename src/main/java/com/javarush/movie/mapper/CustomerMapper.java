package com.javarush.movie.mapper;

import com.javarush.movie.dto.request.CreateCustomerDto;
import com.javarush.movie.dto.response.CustomerResponseDto;
import com.javarush.movie.entity.Address;
import com.javarush.movie.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lastUpdate", ignore = true)
    @Mapping(target = "store", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "createDate", ignore = true)
    @Mapping(target = "payments", ignore = true)
    @Mapping(target = "rentals", ignore = true)
    Customer toEntity(CreateCustomerDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lastUpdate", ignore = true)
    @Mapping(target = "city", ignore = true)
    Address toEntity(CreateCustomerDto.AddressDto dto);

    @Mapping(target = "fullName", expression =
            "java(customer.getFirstName() + \" \" + customer.getLastName())")
    @Mapping(target = "city", source = "address.city.city")
    @Mapping(target = "address", source = "address.address")
    CustomerResponseDto toResponse(Customer customer);
}

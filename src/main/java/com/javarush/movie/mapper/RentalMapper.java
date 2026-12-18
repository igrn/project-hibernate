package com.javarush.movie.mapper;

import com.javarush.movie.dto.response.RentalResponseDto;
import com.javarush.movie.entity.Payment;
import com.javarush.movie.entity.Rental;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface RentalMapper {

    @Mapping(target = "rentalId", source = "rental.id")
    @Mapping(target = "customerFullName", expression =
            "java(rental.getCustomer().getFirstName() + \" \" + rental.getCustomer().getLastName())")
    @Mapping(target = "filmTitle", source = "rental.inventory.film.title")
    @Mapping(target = "paidAmount", source = "payment.amount")
    RentalResponseDto toResponse(Rental rental, Payment payment);

    default RentalResponseDto toResponse(Rental rental) {
        return toResponse(rental, null);
    }
}

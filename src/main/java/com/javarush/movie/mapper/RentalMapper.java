package com.javarush.movie.mapper;

import com.javarush.movie.dto.response.RentalResponseDto;
import com.javarush.movie.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;

@Mapper
public interface RentalMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lastUpdate", ignore = true)
    @Mapping(target = "returnDate", ignore = true)
    @Mapping(target = "payments", ignore = true)
    @Mapping(target = "rentalDate", source = "rentalDate")
    @Mapping(target = "inventory", source = "inventory")
    @Mapping(target = "customer", source = "customer")
    @Mapping(target = "staff", source = "staff")
    Rental toRental(Inventory inventory, Customer customer,
                    Staff staff, LocalDateTime rentalDate);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lastUpdate", ignore = true)
    @Mapping(target = "customer", source = "rental.customer")
    @Mapping(target = "staff", source = "rental.staff")
    @Mapping(target = "rental", source = "rental")
    @Mapping(target = "amount", source = "rental.inventory.film.rentalRate")
    @Mapping(target = "paymentDate", source = "rental.rentalDate")
    Payment toPayment(Rental rental);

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

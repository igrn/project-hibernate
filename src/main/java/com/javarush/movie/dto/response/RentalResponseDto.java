package com.javarush.movie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RentalResponseDto(
        Long rentalId,
        String customerFullName,
        String filmTitle,
        LocalDateTime rentalDate,
        LocalDateTime returnDate,
        BigDecimal paidAmount
) {}

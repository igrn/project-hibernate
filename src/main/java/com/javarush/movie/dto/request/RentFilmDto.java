package com.javarush.movie.dto.request;

public record RentFilmDto(
        Long customerId,
        Long filmId,
        Long storeId,
        Long staffId
) {}

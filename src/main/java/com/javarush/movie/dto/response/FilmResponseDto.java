package com.javarush.movie.dto.response;

import com.javarush.movie.entity.FilmRating;

import java.math.BigDecimal;

public record FilmResponseDto(
        Long id,
        String title,
        Integer releaseYear,
        String language,
        FilmRating rating,
        BigDecimal rentalRate,
        int availableCopies
) {}

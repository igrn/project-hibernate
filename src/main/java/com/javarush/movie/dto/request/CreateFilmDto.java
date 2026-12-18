package com.javarush.movie.dto.request;

import com.javarush.movie.entity.FilmRating;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

public record CreateFilmDto(
        String title,
        String description,
        Integer releaseYear,
        Long languageId,
        Long originalLanguageId,
        Integer rentalDuration,
        BigDecimal rentalRate,
        Integer length,
        BigDecimal replacementCost,
        FilmRating rating,
        List<String> specialFeatures,
        Set<Long> actorIds,
        Set<Long> categoryIds,
        Map<Long, Integer> storeInventories
) {}

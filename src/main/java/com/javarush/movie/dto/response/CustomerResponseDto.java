package com.javarush.movie.dto.response;

public record CustomerResponseDto(
        Long id,
        String fullName,
        String email,
        String city,
        String address
) {}

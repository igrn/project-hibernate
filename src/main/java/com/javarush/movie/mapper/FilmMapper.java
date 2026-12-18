package com.javarush.movie.mapper;

import com.javarush.movie.dto.request.CreateFilmDto;
import com.javarush.movie.dto.response.FilmResponseDto;
import com.javarush.movie.entity.Film;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface FilmMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lastUpdate", ignore = true)
    @Mapping(target = "language", ignore = true)
    @Mapping(target = "originalLanguage", ignore = true)
    @Mapping(target = "actors", ignore = true)
    @Mapping(target = "categories", ignore = true)
    @Mapping(target = "inventories", ignore = true)
    Film toEntity(CreateFilmDto dto);

    @Mapping(target = "language", source = "language.name")
    @Mapping(target = "availableCopies", expression = "java(film.getInventories().size())")
    FilmResponseDto toResponse(Film film);
}

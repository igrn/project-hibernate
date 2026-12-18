package com.javarush.movie.service;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.dto.request.CreateFilmDto;
import com.javarush.movie.dto.response.FilmResponseDto;
import com.javarush.movie.entity.Film;
import com.javarush.movie.entity.Language;
import com.javarush.movie.entity.Store;
import com.javarush.movie.mapper.FilmMapper;
import com.javarush.movie.repository.*;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FilmService {
    private final FilmRepository filmRepository;
    private final LanguageRepository languageRepository;
    private final ActorRepository actorRepository;
    private final CategoryRepository categoryRepository;
    private final StoreRepository storeRepository;
    private final FilmMapper mapper;

    public FilmResponseDto releaseNewFilm(CreateFilmDto dto) {
        Film film = mapper.toEntity(dto);

        Language language = languageRepository.findById(dto.languageId()).orElseThrow();
        film.setLanguage(language);

        if (dto.originalLanguageId() != null) {
            Language originalLanguage = languageRepository.findById(dto.originalLanguageId())
                    .orElseThrow();
            film.setOriginalLanguage(originalLanguage);
        }

        actorRepository.findAllById(dto.actorIds()).forEach(film::addActor);
        categoryRepository.findAllById(dto.categoryIds()).forEach(film::addCategory);

        dto.storeInventories().forEach((storeId, copies) -> {
            Store store = storeRepository.findById(storeId).orElseThrow();
            for (int i = 0; i < copies; i++) {
                film.addInventory(store);
            }
        });

        Film saved = filmRepository.save(film);
        return mapper.toResponse(saved);
    }
}

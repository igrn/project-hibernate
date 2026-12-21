package com.javarush.movie.service;

import com.javarush.movie.common.annotation.Service;
import com.javarush.movie.dto.request.CreateFilmDto;
import com.javarush.movie.dto.response.FilmResponseDto;
import com.javarush.movie.entity.Film;
import com.javarush.movie.entity.Language;
import com.javarush.movie.entity.Store;
import com.javarush.movie.mapper.FilmMapper;
import com.javarush.movie.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class FilmService {
    private final ActorRepository actorRepository;
    private final CategoryRepository categoryRepository;
    private final FilmRepository filmRepository;
    private final LanguageRepository languageRepository;
    private final StoreRepository storeRepository;
    private final FilmMapper mapper;

    public FilmResponseDto releaseNewFilm(CreateFilmDto dto) {
        Film film = mapper.toEntity(dto);

        Language language = languageRepository.findById(dto.languageId()).orElseThrow();
        film.setLanguage(language);
        if (dto.originalLanguageId() != null) {
            Language originalLanguage = languageRepository.getReferenceById(dto.originalLanguageId());
            film.setOriginalLanguage(originalLanguage);
        }

        dto.actorIds().stream()
                .map(actorRepository::getReferenceById)
                .forEach(film::addActor);

        dto.categoryIds().stream()
                .map(categoryRepository::getReferenceById)
                .forEach(film::addCategory);

        dto.storeInventories().forEach((storeId, copies) -> {
            Store store = storeRepository.getReferenceById(storeId);
            for (int i = 0; i < copies; i++) {
                film.addInventory(store);
            }
        });
        return mapper.toResponse(filmRepository.save(film));
    }
}

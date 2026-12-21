package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Film;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class FilmRepository extends BaseRepository<Film> {
    public FilmRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

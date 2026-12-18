package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Film;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class FilmRepository extends BaseRepository<Film> {
    public FilmRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Language;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class LanguageRepository extends BaseRepository<Language> {
    public LanguageRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

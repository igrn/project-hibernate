package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Language;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class LanguageRepository extends BaseRepository<Language> {
    public LanguageRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

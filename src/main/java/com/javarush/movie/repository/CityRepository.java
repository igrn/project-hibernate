package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.City;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class CityRepository extends BaseRepository<City> {
    public CityRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

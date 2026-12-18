package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.City;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class CityRepository extends BaseRepository<City> {
    public CityRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

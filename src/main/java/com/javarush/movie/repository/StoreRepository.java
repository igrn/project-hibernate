package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Store;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class StoreRepository extends BaseRepository<Store> {
    public StoreRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Store;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class StoreRepository extends BaseRepository<Store> {
    public StoreRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

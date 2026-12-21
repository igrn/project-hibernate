package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Actor;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class ActorRepository extends BaseRepository<Actor> {
    public ActorRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

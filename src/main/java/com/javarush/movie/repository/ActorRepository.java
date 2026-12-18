package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Actor;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class ActorRepository extends BaseRepository<Actor> {
    public ActorRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

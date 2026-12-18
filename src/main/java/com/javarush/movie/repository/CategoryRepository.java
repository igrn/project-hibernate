package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Category;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class CategoryRepository extends BaseRepository<Category> {
    public CategoryRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

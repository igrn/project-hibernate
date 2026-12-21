package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Category;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class CategoryRepository extends BaseRepository<Category> {
    public CategoryRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

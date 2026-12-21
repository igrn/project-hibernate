package com.javarush.movie.repository.base;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {

    Optional<T> findById(Long id);

    T getReferenceById(Long id);

    List<T> findAll();

    T save(T entity);

    void delete(T entity);
}

package com.javarush.movie.repository.base;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface Repository<T> {

    Optional<T> findById(Long id);

    List<T> findAll();

    List<T> findAllById(Collection<Long> ids);

    T save(T entity);

    void delete(T entity);
}

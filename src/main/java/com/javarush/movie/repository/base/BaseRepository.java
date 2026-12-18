package com.javarush.movie.repository.base;

import com.javarush.movie.entity.BaseEntity;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.SessionFactory;

import java.lang.reflect.ParameterizedType;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepository<T extends BaseEntity> implements Repository<T> {
    protected final SessionFactory sessionFactory;
    private final Class<T> entityClass;

    @SuppressWarnings("unchecked")
    protected BaseRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
        var type = (ParameterizedType) getClass().getGenericSuperclass();
        entityClass = (Class<T>) type.getActualTypeArguments()[0];
    }

    @Override
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(
                sessionFactory.fromTransaction(session -> session.find(entityClass, id))
        );
    }

    @Override
    public List<T> findAll() {
        return sessionFactory.fromTransaction(session -> {
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<T> query = criteriaBuilder.createQuery(entityClass);
            query.from(entityClass);
            return session.createSelectionQuery(query).list();
        });
    }

    @Override
    public List<T> findAllById(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) return List.of();

        return sessionFactory.fromTransaction(session -> {
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<T> query = criteriaBuilder.createQuery(entityClass);
            Root<T> root = query.from(entityClass);
            query.where(root.get("id").in(ids));
            return session.createSelectionQuery(query).list();
        });
    }

    @Override
    public T save(T entity) {
        return sessionFactory.fromTransaction(session -> {
            if (entity.getId() == null) {
                session.persist(entity);
                return entity;
            } else {
                return session.merge(entity);
            }
        });
    }

    @Override
    public void delete(T entity) {
        sessionFactory.inTransaction(session -> session.remove(entity));
    }
}

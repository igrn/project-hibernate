package com.javarush.movie.repository.base;

import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.BaseEntity;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import org.hibernate.Session;

import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepository<T extends BaseEntity> implements Repository<T> {
    protected final SessionHolder sessionHolder;
    private final Class<T> entityClass;

    @SuppressWarnings("unchecked")
    protected BaseRepository(SessionHolder sessionHolder) {
        this.sessionHolder = sessionHolder;
        var type = (ParameterizedType) getClass().getGenericSuperclass();
        entityClass = (Class<T>) type.getActualTypeArguments()[0];
    }

    @Override
    public Optional<T> findById(Long id) {
        Session session = sessionHolder.getSession();
        return Optional.ofNullable(session.find(entityClass, id));
    }

    @Override
    public T getReferenceById(Long id) {
        return sessionHolder.getSession().getReference(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        Session session = sessionHolder.getSession();
        CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
        CriteriaQuery<T> query = criteriaBuilder.createQuery(entityClass);
        query.from(entityClass);
        return session.createSelectionQuery(query).list();
    }

    @Override
    public T save(T entity) {
        Session session = sessionHolder.getSession();
        if (entity.getId() == null) {
            session.persist(entity);
            return entity;
        } else {
            return session.merge(entity);
        }
    }

    @Override
    public void delete(T entity) {
        sessionHolder.getSession().remove(entity);
    }
}

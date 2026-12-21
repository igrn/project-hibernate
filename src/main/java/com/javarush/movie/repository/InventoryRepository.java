package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Inventory;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.Session;

import java.util.Optional;

@Component
public class InventoryRepository extends BaseRepository<Inventory> {

    public InventoryRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }

    public Optional<Inventory> findAvailableInventory(Long filmId, Long storeId) {
        Session session = sessionHolder.getSession();
        String hql = """
                SELECT i FROM Inventory i
                       JOIN FETCH i.film
                       LEFT JOIN i.rentals r
                       ON r.returnDate IS NULL
                 WHERE i.film.id = :filmId
                   AND i.store.id = :storeId
                   AND r.id IS NULL
                """;
        return session.createSelectionQuery(hql, Inventory.class)
                .setParameter("filmId", filmId)
                .setParameter("storeId", storeId)
                .setMaxResults(1)
                .uniqueResultOptional();
    }
}

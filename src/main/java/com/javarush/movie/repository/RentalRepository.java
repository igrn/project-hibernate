package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Rental;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

import java.util.Optional;

@Component
public class RentalRepository extends BaseRepository<Rental> {

    public RentalRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }

    public Optional<Rental> findActiveRental(Long customerId, Long filmId) {
        return sessionFactory.fromTransaction(session -> {
                    String hql = """
                            SELECT r FROM Rental r
                                   JOIN FETCH r.customer
                                   JOIN FETCH r.inventory i
                                   JOIN FETCH i.film
                             WHERE r.customer.id = :customerId
                               AND i.film.id = :filmId
                               AND r.returnDate IS NULL
                             ORDER BY r.rentalDate ASC
                            """;

//            SELECT r FROM Rental r
//            WHERE r.customer.id = :customerId
//            AND r.inventory.film.id = :filmId
//            AND r.returnDate IS NULL
//            ORDER BY r.rentalDate ASC
                    return session.createSelectionQuery(hql, Rental.class)
                            .setParameter("customerId", customerId)
                            .setParameter("filmId", filmId)
                            .setMaxResults(1)
                            .uniqueResultOptional();
                }
        );
    }
}

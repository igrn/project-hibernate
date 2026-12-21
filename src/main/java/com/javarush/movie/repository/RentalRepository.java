package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Rental;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.Session;

import java.util.Optional;

@Component
public class RentalRepository extends BaseRepository<Rental> {

    public RentalRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }

    public Optional<Rental> findActiveRental(Long customerId, Long filmId) {
        Session session = sessionHolder.getSession();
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
        return session.createSelectionQuery(hql, Rental.class)
                .setParameter("customerId", customerId)
                .setParameter("filmId", filmId)
                .setMaxResults(1)
                .uniqueResultOptional();
    }
}

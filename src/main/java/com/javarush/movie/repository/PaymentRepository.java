package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Payment;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class PaymentRepository extends BaseRepository<Payment> {
    public PaymentRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

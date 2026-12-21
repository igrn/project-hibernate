package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Payment;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class PaymentRepository extends BaseRepository<Payment> {
    public PaymentRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

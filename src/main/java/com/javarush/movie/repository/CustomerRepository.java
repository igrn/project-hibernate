package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Customer;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class CustomerRepository extends BaseRepository<Customer> {
    public CustomerRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

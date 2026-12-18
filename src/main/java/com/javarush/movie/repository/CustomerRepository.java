package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.entity.Customer;
import com.javarush.movie.repository.base.BaseRepository;
import org.hibernate.SessionFactory;

@Component
public class CustomerRepository extends BaseRepository<Customer> {

    public CustomerRepository(SessionFactory sessionFactory) {
        super(sessionFactory);
    }
}

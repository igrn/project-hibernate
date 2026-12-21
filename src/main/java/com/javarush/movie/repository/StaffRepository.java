package com.javarush.movie.repository;

import com.javarush.movie.common.annotation.Component;
import com.javarush.movie.common.transaction.SessionHolder;
import com.javarush.movie.entity.Staff;
import com.javarush.movie.repository.base.BaseRepository;

@Component
public class StaffRepository extends BaseRepository<Staff> {
    public StaffRepository(SessionHolder sessionHolder) {
        super(sessionHolder);
    }
}

package com.javarush.movie.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "country")
@AttributeOverride(
        name = "id", column = @Column(name = "country_id", nullable = false)
)
public class Country extends BaseEntity {

    @Column(name = "country", nullable = false, length = 50)
    private String country;

    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "country")
    private Set<City> cities = new HashSet<>();
}

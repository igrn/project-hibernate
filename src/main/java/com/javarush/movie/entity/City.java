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
@Table(name = "city")
@AttributeOverride(
        name = "id", column = @Column(name = "city_id", nullable = false)
)
public class City extends BaseEntity {

    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "city")
    private Set<Address> addresses = new HashSet<>();
}

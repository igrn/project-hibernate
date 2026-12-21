package com.javarush.movie.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "inventory")
@AttributeOverride(
        name = "id", column = @Column(name = "inventory_id", nullable = false)
)
public class Inventory extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false)
    private Film film;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "inventory")
    private List<Rental> rentals = new ArrayList<>();
}

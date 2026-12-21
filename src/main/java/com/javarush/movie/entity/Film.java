package com.javarush.movie.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "film")
@AttributeOverride(
        name = "id", column = @Column(name = "film_id", nullable = false)
)
public class Film extends BaseEntity {

    @Column(name = "title", nullable = false, length = 128)
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "release_year")
    private Integer releaseYear;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "language_id", nullable = false)
    private Language language;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "original_language_id")
    private Language originalLanguage;

    @Column(name = "rental_duration", nullable = false)
    private Integer rentalDuration = 3;

    @Column(name = "rental_rate", nullable = false, precision = 4, scale = 2)
    private BigDecimal rentalRate = new BigDecimal("4.99");

    @Column(name = "length")
    private Integer length;

    @Column(name = "replacement_cost", nullable = false, precision = 5, scale = 2)
    private BigDecimal replacementCost =  new BigDecimal("19.99");

    @Enumerated(EnumType.STRING)
    @Column(name = "rating", nullable = false)
    private FilmRating rating;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "special_features", nullable = false, columnDefinition = "json")
    private List<String> specialFeatures = new ArrayList<>();

    @Setter(AccessLevel.NONE)
    @ManyToMany
    @JoinTable(
            name = "film_actor",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private Set<Actor> actors = new HashSet<>();

    @Setter(AccessLevel.NONE)
    @ManyToMany
    @JoinTable(
            name = "film_category",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "film", cascade = CascadeType.PERSIST)
    private List<Inventory> inventories = new ArrayList<>();

    public void addActor(Actor actor) {
        actors.add(actor);
    }

    public void addCategory(Category category) {
        categories.add(category);
    }

    public void addInventory(Store store) {
        Inventory inventory = new Inventory();
        inventory.setFilm(this);
        inventory.setStore(store);
        inventories.add(inventory);
    }
}

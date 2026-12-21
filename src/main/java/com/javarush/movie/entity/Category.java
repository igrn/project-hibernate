package com.javarush.movie.entity;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "category")
@AttributeOverride(
        name = "id", column = @Column(name = "category_id", nullable = false)
)
public class Category extends BaseEntity {

    @Column(name = "name", nullable = false, length = 25)
    private String name;
}

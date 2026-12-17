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
@Table(name = "language")
@AttributeOverride(
        name = "id", column = @Column(name = "language_id", nullable = false)
)
public class Language extends BaseEntity {

    @Column(name = "name", nullable = false, length = 20)
    private String name;
}

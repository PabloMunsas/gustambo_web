package com.gustambosos.backend_gustambos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "spirits", uniqueConstraints = @UniqueConstraint(columnNames = {"name", "variant_id", "season_id"}))
@Getter
@Setter
@NoArgsConstructor
public class Spirit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}

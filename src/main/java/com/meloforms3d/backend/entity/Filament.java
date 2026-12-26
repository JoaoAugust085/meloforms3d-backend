package com.meloforms3d.backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity                       
@Table(name = "filaments")
@Getter
@Setter
@NoArgsConstructor
public class Filament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String brand;

    @Column(nullable = false, length = 30)
    private String material;

    @Column(nullable = false, length = 50)
    private String color;

    @Column(nullable = false)
    private Integer stockGrams;
}
package com.example.ejercicio9;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Agroquimico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String composicion;

    @ManyToMany(mappedBy = "agroquimicos")
    private List<Siembra> siembras = new ArrayList<>();
}
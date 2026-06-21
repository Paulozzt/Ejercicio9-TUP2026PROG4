package com.example.ejercicio9;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Campo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "hectareas_totales", nullable = false)
    private Double hectareasTotales;

    @ManyToOne(optional = false)
    @JoinColumn(name = "productor_id", nullable = false)
    private Productor productor;

    @OneToMany(mappedBy = "campo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lote> lotes = new ArrayList<>();
}
package com.example.ejercicio9;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Siembra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(nullable = false)
    private String estado;

    @ManyToOne(optional = false)
    @JoinColumn(name = "lote_id", nullable = false)
    private Lote lote;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cultivo_id", nullable = false)
    private Cultivo cultivo;

    @ManyToMany
    @JoinTable(
            name = "siembra_agroquimico",
            joinColumns = @JoinColumn(name = "siembra_id"),
            inverseJoinColumns = @JoinColumn(name = "agroquimico_id")
    )
    private List<Agroquimico> agroquimicos = new ArrayList<>();
}
package com.example.ejercicio9;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Lote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private Double superficie;

    @ManyToOne(optional = false)
    @JoinColumn(name = "campo_id", nullable = false)
    private Campo campo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "suelo_id", nullable = false)
    private Suelo suelo;

    @OneToMany(mappedBy = "lote", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Siembra> siembras = new ArrayList<>();
}
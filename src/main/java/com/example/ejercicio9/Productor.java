package com.example.ejercicio9;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "productores")
public class Productor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String cuit;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "perfil_productor_id")
    private PerfilProductor perfilProductor;

    @OneToMany(mappedBy = "productor", cascade = CascadeType.ALL)
    private List<Campo> campos = new ArrayList<>();
}




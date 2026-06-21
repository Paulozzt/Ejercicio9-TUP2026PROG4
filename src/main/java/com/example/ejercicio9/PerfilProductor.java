package com.example.ejercicio9;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class PerfilProductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "contacto_emergencia", nullable = false)
    private String contactoEmergencia;

    private String observaciones;

    @OneToOne(mappedBy = "perfilProductor")
    private Productor productor;
}
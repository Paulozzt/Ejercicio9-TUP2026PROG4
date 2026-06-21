package com.example.ejercicio9;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Cultivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "tipo_grano", nullable = false)
    private String tipoGrano;

    @OneToMany(mappedBy = "cultivo")
    private List<Siembra> siembras = new ArrayList<>();
}
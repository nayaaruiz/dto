package com.salesianostriana.dam.ejercicio01.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido1;
    private String apellido2;
    private String telefono;
    private String email;

    @OneToOne(cascade = CascadeType.ALL) // Relación 1:1
    @JoinColumn(name = "direccion_id")
    private Direccion direccion;

    @ManyToOne // Relación N:1
    @JoinColumn(name = "curso_id")
    private Curso curso;

}
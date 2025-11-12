package com.salesianostriana.dam.ejercicio01.DTO;

import com.salesianostriana.dam.ejercicio01.domain.Curso;
import com.salesianostriana.dam.ejercicio01.domain.Direccion;

public record AlumnoDTO(
        String nombre,
        String apellidos,
        String email,
        Curso curso,
        Direccion direccion
) {}
package com.salesianostriana.dam.ejercicio01.mapper;

import com.salesianostriana.dam.ejercicio01.DTO.AlumnoDTO;
import com.salesianostriana.dam.ejercicio01.domain.Alumno;
import lombok.experimental.*;

@UtilityClass
public class AlumnoMapperManual {

    public AlumnoDTO toDto(Alumno alumno) {
        if (alumno == null) return null;

        return new AlumnoDTO(
                alumno.getNombre(),
                alumno.getApellido1() + " " + alumno.getApellido2(),
                alumno.getEmail(),
                alumno.getCurso(),
                alumno.getDireccion()
        );
    }

    public Alumno toEntity(AlumnoDTO dto) {
        if (dto == null) return null;

        return Alumno.builder()
                .nombre(dto.nombre())
                .apellido1(dto.apellidos())
                .apellido2(dto.apellidos())
                .email(dto.email())
                .curso(dto.curso())
                .direccion(dto.direccion())
                .build();
    }

}
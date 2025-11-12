package com.salesianostriana.dam.ejercicio01.mapper;

import com.salesianostriana.dam.ejercicio01.DTO.AlumnoDTO;
import com.salesianostriana.dam.ejercicio01.domain.Alumno;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AlumnoMapper {

    AlumnoDTO toDto(Alumno alumno);

    @InheritInverseConfiguration
    Alumno toEntity(AlumnoDTO dto);
}
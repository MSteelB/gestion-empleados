package com.proyecto.gestionempleados.dto;

import java.time.LocalDate;

public record EmpleadoResponseDTO(
    Long id,
    String nombre,
    String apellido,
    String email,
    String departamento,
    LocalDate fechaAlta
){}

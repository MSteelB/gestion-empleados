package com.proyecto.gestionempleados.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.*;


public record EmpleadoRequestDTO (
    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    String nombre,

    @NotBlank(message = "Los apellidos no pueden estar vacíos")
    String apellidos,

    @Email(message = "El formato del email no es válido")
    @NotBlank(message = "El email no puede estar vacío")
    String email,

    @NotBlank(message = "El departamento no puede estar vacío")
    String departamento,

    @NotNull(message = "La fecha de alta no puede ser nula")
    LocalDate fechaAlta
){}

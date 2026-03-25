package com.proyecto.gestionempleados.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO (
    @NotBlank(message = "El usuario no puede estar vacío")
    String username,

    @NotBlank(message = "la contraseña no puede estar vacía")
    String password
) {}

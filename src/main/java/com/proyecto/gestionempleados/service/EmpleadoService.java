package com.proyecto.gestionempleados.service;

import java.util.List;

import com.proyecto.gestionempleados.dto.EmpleadoResponseDTO;

public interface EmpleadoService {
    List<EmpleadoResponseDTO> findAll();
    EmpleadoResponseDTO findById(Long id);
    EmpleadoResponseDTO create(EmpleadoResponseDTO request);
    EmpleadoResponseDTO update(Long id, EmpleadoResponseDTO request);
    void delete(Long id);
}

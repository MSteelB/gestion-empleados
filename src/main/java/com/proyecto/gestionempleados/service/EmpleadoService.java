package com.proyecto.gestionempleados.service;

import java.util.List;

import com.proyecto.gestionempleados.dto.EmpleadoRequestDTO;
import com.proyecto.gestionempleados.dto.EmpleadoResponseDTO;

public interface EmpleadoService {
    List<EmpleadoResponseDTO> findAll();
    EmpleadoResponseDTO findById(Long id);
    EmpleadoResponseDTO create(EmpleadoRequestDTO request);
    EmpleadoResponseDTO update(Long id, EmpleadoRequestDTO request);
    void delete(Long id);
}

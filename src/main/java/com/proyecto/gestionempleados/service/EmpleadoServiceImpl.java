package com.proyecto.gestionempleados.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.gestionempleados.dto.EmpleadoRequestDTO;
import com.proyecto.gestionempleados.dto.EmpleadoResponseDTO;
import com.proyecto.gestionempleados.exception.ResourceNotFoundException;
import com.proyecto.gestionempleados.model.Empleado;
import com.proyecto.gestionempleados.repository.EmpleadoRepository;

@Service
@Transactional
public class EmpleadoServiceImpl implements EmpleadoService{

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoServiceImpl (EmpleadoRepository empleadoRepository){
        this.empleadoRepository = empleadoRepository;
    }

    @Override
    @Transactional(readOnly =  true)
    public List<EmpleadoResponseDTO> findAll() {
        return empleadoRepository.findAll()
            .stream()
            .map(this::toResponseDTO)
            .toList();
    }

    @Override
    @Transactional(readOnly =  true)
    public EmpleadoResponseDTO findById(Long id) {
        Empleado empleado = empleadoRepository.findById(id).orElseThrow( ()-> new ResourceNotFoundException("Empleado no encontrado " +id));
 
        return  toResponseDTO(empleado);
    }

    @Override
    public EmpleadoResponseDTO create(EmpleadoRequestDTO request) {
        Empleado empleado = toEntity(request);
        Empleado saved = empleadoRepository.save(empleado);
        return toResponseDTO(saved);
    }

    @Override
    public EmpleadoResponseDTO update(Long id, EmpleadoRequestDTO request) {
        Empleado empleado = empleadoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con id: " + id));

        empleado.setNombre(request.nombre());
        empleado.setApellidos(request.apellidos());
        empleado.setEmail(request.email());
        empleado.setDepartamento(request.departamento());
        empleado.setFechaAlta(request.fechaAlta());

        return toResponseDTO(empleadoRepository.save(empleado));
    }

    @Override
    public void delete(Long id) {
        if (!empleadoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Empleado no encontrado con id: " + id);
        }
        empleadoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmpleadoResponseDTO> findAllPaginated(String departamento, Pageable pageable){
        if(departamento != null && !departamento.isBlank()){
            return empleadoRepository.findByDepartamentoContainingIgnoreCase(departamento, pageable)
            .map(this::toResponseDTO);
        }

        return empleadoRepository.findAll(pageable).map(this::toResponseDTO);
    }

    //-----------------------------------
    // MAPPING
    //-----------------------------------
    private EmpleadoResponseDTO toResponseDTO(Empleado empleado){
        return new EmpleadoResponseDTO(
            empleado.getId(),
            empleado.getNombre(),
            empleado.getApellidos(),
            empleado.getEmail(),
            empleado.getDepartamento(),
            empleado.getFechaAlta()
        );
    }

    private Empleado toEntity(EmpleadoRequestDTO dto){
        Empleado empleado = new Empleado();
        empleado.setNombre(dto.nombre());
        empleado.setApellidos(dto.apellidos());
        empleado.setEmail(dto.email());
        empleado.setDepartamento(dto.departamento());
        empleado.setFechaAlta(dto.fechaAlta());
        return empleado;
    }
    
}

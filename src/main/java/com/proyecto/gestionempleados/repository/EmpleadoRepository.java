package com.proyecto.gestionempleados.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proyecto.gestionempleados.model.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long>{

    //Spring data que genera SQL automáticamente a partir del nombre del método
    Optional<Empleado> findByEmail(String email);
    boolean existsByEmail(String email);
    Page<Empleado> findByDepartamentoContainingIgnoreCase(String departamento, Pageable pageable);
    
    // Esto es todo lo que necesitas para tener findAll, findById, save, deleteById y más, completamente funcionales. 
    // JpaRepository<Empleado, Long> le dice a Spring: "esta interfaz trabaja con la entidad Empleado y su clave primaria es de tipo Long". Spring genera la implementación en tiempo de ejecución, no hay que escribirla.


} 

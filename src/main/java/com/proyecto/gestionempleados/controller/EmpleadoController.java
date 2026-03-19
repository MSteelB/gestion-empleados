package com.proyecto.gestionempleados.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.gestionempleados.dto.EmpleadoRequestDTO;
import com.proyecto.gestionempleados.dto.EmpleadoResponseDTO;
import com.proyecto.gestionempleados.service.EmpleadoService;

import jakarta.validation.Valid;

@RestController //Combina @Controller + @ResponseBody. Todo lo que devuelven los métodos se serializa automáticamente a JSON 
@RequestMapping("/api/v1/empleados") //Prefijo común para todos los endpoints
public class EmpleadoController {
    
    private final EmpleadoService empleadoService;

    public EmpleadoController (EmpleadoService empleadoService){
        this.empleadoService = empleadoService;
    }

    //GET /api/v1/empleados
    //ResponseEntity Permite controlar el código HTTP de la respuesta de forma explícita
    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> findAll() {
        return ResponseEntity.ok(empleadoService.findAll());
    }

    // GET /api/v1/empleados/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(empleadoService.findById(id));
    }

    // POST /api/v1/empleados
    // @vValid Le dice a Spring que valide el DTO antes de que llegue al Service. 
    // Sin esto, las anotaciones @NotBlank del Record no tendrían efecto
    // HttpStatus.CREATED devuelve 201 si es correcto. Estandar Rest
    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> create(@Valid @RequestBody EmpleadoRequestDTO request) {
        EmpleadoResponseDTO created = empleadoService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/v1/empleados/{id}
    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody EmpleadoRequestDTO request) {
        return ResponseEntity.ok(empleadoService.update(id, request));
    }

    // DELETE /api/v1/empleados/{id}
    // Void + noContent(). Delete exitoso devuelve 204. No content sin cuerpo en respuesta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        empleadoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

package com.proyecto.gestionempleados.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;


@RestController //Combina @Controller + @ResponseBody. Todo lo que devuelven los métodos se serializa automáticamente a JSON 
@RequestMapping("/api/v1/empleados") //Prefijo común para todos los endpoints
@Tag(name = "Empleados", description = "Operaciones de gestión de empleados") //Agrupa los endpoints con un nombre y descripcion en Swagger
public class EmpleadoController {
    
    private final EmpleadoService empleadoService;

    public EmpleadoController (EmpleadoService empleadoService){
        this.empleadoService = empleadoService;
    }

    //GET /api/v1/empleados
    //ResponseEntity Permite controlar el código HTTP de la respuesta de forma explícita
    @GetMapping
    @Operation(summary = "Obtener todos los empleados") //Titulo descriptivo de la operacion
    @ApiResponse(responseCode = "200", description = "Lista de empleados recuperados") //Documenta cada respuesta http
    public ResponseEntity<List<EmpleadoResponseDTO>> findAll() {
        return ResponseEntity.ok(empleadoService.findAll());
    }

    // GET /api/v1/empleados/{id}
    @GetMapping("/{id}")
    @Operation(summary = "Obtener empleado por ID")
    @ApiResponses({ 
        @ApiResponse(responseCode = "200", description = "Empleado encontrado"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<EmpleadoResponseDTO> findById(@Parameter(description = "ID del empleado") @PathVariable Long id) { //@Parameter describe el parámetro de entrada
        return ResponseEntity.ok(empleadoService.findById(id));
    }

    // POST /api/v1/empleados
    // @vValid Le dice a Spring que valide el DTO antes de que llegue al Service. 
    // Sin esto, las anotaciones @NotBlank del Record no tendrían efecto
    // HttpStatus.CREATED devuelve 201 si es correcto. Estandar Rest
    @PostMapping
    @Operation(summary = "Crear nueva entidad empleado")
    @ApiResponses({ 
        @ApiResponse(responseCode = "201", description = "Empleado generado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada no válidos")
    })
    public ResponseEntity<EmpleadoResponseDTO> create(@Valid @RequestBody EmpleadoRequestDTO request) {
        EmpleadoResponseDTO created = empleadoService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/v1/empleados/{id}
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un empleado existente")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Empleado actualizado correctamente"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<EmpleadoResponseDTO> update(
             @Parameter(description = "ID del empleado") @PathVariable Long id,
            @Valid @RequestBody EmpleadoRequestDTO request) {
        return ResponseEntity.ok(empleadoService.update(id, request));
    }

    // DELETE /api/v1/empleados/{id}
    // Void + noContent(). Delete exitoso devuelve 204. No content sin cuerpo en respuesta
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un empleado")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Empleado eliminado correctamente"),
        @ApiResponse(responseCode = "404", description = "Empleado no encontrado")
    })
    public ResponseEntity<Void> delete( @Parameter(description = "ID del empleado") @PathVariable Long id) {
        empleadoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/paginado")
    @Operation(summary = "Obtener empleados paginados con filtro opcional de departamento")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Pagina de empleados obtenida correctamente")
    })
    public ResponseEntity<Page<EmpleadoResponseDTO>> findAllPaginated(
        @Parameter(description = "Filtro de departamento (opcional)") @RequestParam(required = false) String departamento,
        @Parameter(description = "Número de pagina") @RequestParam(defaultValue = "0") int page,
        @Parameter(description = "Tamaño de pagina") @RequestParam(defaultValue="5") int size,
        @Parameter(description = "Campo por el que se ordena") @RequestParam(defaultValue="apellidos") String sortBy) {
        
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));    
        return ResponseEntity.ok(empleadoService.findAllPaginated(departamento, pageable));
    }
    
}

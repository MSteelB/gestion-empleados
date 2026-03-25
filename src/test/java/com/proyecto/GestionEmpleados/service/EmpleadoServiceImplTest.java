package com.proyecto.GestionEmpleados.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.proyecto.gestionempleados.dto.EmpleadoRequestDTO;
import com.proyecto.gestionempleados.dto.EmpleadoResponseDTO;
import com.proyecto.gestionempleados.exception.ResourceNotFoundException;
import com.proyecto.gestionempleados.model.Empleado;
import com.proyecto.gestionempleados.repository.EmpleadoRepository;
import com.proyecto.gestionempleados.service.EmpleadoServiceImpl;

@ExtendWith(MockitoExtension.class)
public class EmpleadoServiceImplTest {
    @Mock
    EmpleadoRepository empleadoRepository;

    @InjectMocks
    EmpleadoServiceImpl empleadoService;

    //--------------------
    // DATOS DE PRUEBA
    //--------------------
    private Empleado empleado;
    private EmpleadoRequestDTO requestDTO;

    @BeforeEach // Se ejecuta antes de cada test. Aquí preparamos los datos comunes para no repetirlos en cada test
    void setUp() {
        empleado = new Empleado(
        1L,
        "Juan",
        "García López",
        "juan.garcia@empresa.com",
        "Desarrollo",
        LocalDate.of(2023, 1, 15));

        requestDTO = new EmpleadoRequestDTO(
        "Juan",
        "García López",
        "juan.garcia@empresa.com",
        "Desarrollo",
        LocalDate.of(2023, 1, 15));
    }

    //------------------------
    // FIND ALL
    //------------------------

    @Test
    @DisplayName("findAll - debe devolver la lista completa de empleados") // Nombre legible del test en el informe de resultados
    void findAll_devolverListaCompletaEmpleados(){
        // Preparacion
        when(empleadoRepository.findAll()).thenReturn(List.of(empleado));

        // Accion
        List<EmpleadoResponseDTO> listaEmpleados = empleadoService.findAll();

        // Comprobacion
        assertThat(listaEmpleados).hasSize(1);
        assertThat(listaEmpleados.get(0).nombre()).isEqualTo("Juan");
        verify(empleadoRepository, times(1)).findAll();
    }

    //------------------------
    // FIND BY ID
    //------------------------

    @Test
    @DisplayName("findById - debe devolver empleado cuando existe")
    void findById_devolverEmpleadoCuandoExista(){
        // Preparacion
        when(empleadoRepository.findById(1L)).thenReturn(Optional.of(empleado));

        // Accion
        EmpleadoResponseDTO empleadoResponse = empleadoService.findById(1L);

        // Comprobacion
        assertThat(empleadoResponse.id()).isEqualTo(1L);
        assertThat(empleadoResponse.nombre()).isEqualTo("Juan");
        assertThat(empleadoResponse.email()).isEqualTo("juan.garcia@empresa.com");
    }

    @Test
    @DisplayName("findById - debe lanzar excepcion cuando no existe empleado")
    void findById_devolverExcepcion_CuandoNoExiste() {
        // Preparacion
        when(empleadoRepository.findById(99L)).thenReturn(Optional.empty());

        // Accion
        assertThatThrownBy(() -> empleadoService.findById(99L)) // Verifica que un bloque de código lanza una excepción concreta
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("99");
    }

     // -------------------------------------------------------
    // create
    // -------------------------------------------------------

    @Test
    @DisplayName("create - debe guardar y devolver el empleado creado")
    void create_deberiaGuardarYRetornarEmpleado() {
        // ARRANGE
        when(empleadoRepository.save(any(Empleado.class))).thenReturn(empleado);

        // ACT
        EmpleadoResponseDTO resultado = empleadoService.create(requestDTO);

        // ASSERT
        assertThat(resultado.nombre()).isEqualTo("Juan");
        assertThat(resultado.email()).isEqualTo("juan.garcia@empresa.com");
        verify(empleadoRepository, times(1)).save(any(Empleado.class)); //Comprueba que el mock fue llamado, cuántas veces y con qué parámetros
    }

    // -------------------------------------------------------
    // delete
    // -------------------------------------------------------

    @Test
    @DisplayName("delete - debe eliminar cuando el empleado existe")
    void delete_deberiaEliminar_cuandoExiste() {
        // ARRANGE
        when(empleadoRepository.existsById(1L)).thenReturn(true);

        // ACT
        empleadoService.delete(1L);

        // ASSERT
        verify(empleadoRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("delete - debe lanzar excepción cuando no existe")
    void delete_deberiaLanzarExcepcion_cuandoNoExiste() {
        // ARRANGE
        when(empleadoRepository.existsById(99L)).thenReturn(false);

        // ACT + ASSERT
        assertThatThrownBy(() -> empleadoService.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
 
        verify(empleadoRepository, never()).deleteById(any()); // Verifica que un método del mock no fue llamado. En el delete fallido, no debe llamarse a deleteById
    }
}

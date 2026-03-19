package com.proyecto.gestionempleados.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity // Indica que esta clase es una tabla
@Table(name = "empleados") // Nombre explícito de la tabla
public class Empleado {
    
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY) //clave primaria auto-incremental
    private long id;

    @NotBlank(message = "el nombre no puede estar vacío")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    @Column(nullable = false, length = 50)
    private String nombre;

    @NotBlank(message = "el apellido no puede estar vacío")
    @Column(nullable = false, length =50)
    private String apellidos;

    @Email(message = "El formato del email no es válido")
    @NotBlank(message = "el email no puede estar vacío")
    @Column(nullable = false, unique = true, length=100)
    private String email;

    @NotBlank(message = "el departamento no puede estar vacío")
    @Column(nullable = false, length = 50)
    private String departamento;

    @NotNull(message = "la fecha de alta no puede ser nula")
    @Column(nullable = false)
    private LocalDate fechaAlta;

    //-------------------------
    // Constructores
    //-------------------------

    public Empleado() {}

    public Empleado (long id, String nombre, String apellidos, String email, String departamento, LocalDate fechaAlta){
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.departamento = departamento;
        this.fechaAlta = fechaAlta;
    }

    //---------------------------
    // Getters y Setters
    //---------------------------
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }

}

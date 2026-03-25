package com.proyecto.gestionempleados.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.gestionempleados.dto.LoginRequestDTO;
import com.proyecto.gestionempleados.dto.LoginResponseDTO;
import com.proyecto.gestionempleados.security.JwtUtil;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/auth")
@Tag(name ="Autenticación", description = "Operaciones de login y autenticacion")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    
    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil){
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    @Operation(summary = "Login - devuelve un token JWT si las credenciales son correctas")
    public ResponseEntity<?> login (@Valid @RequestBody LoginRequestDTO request) {
        try {
            //Authentication Manager es componente de Spring que comprueba las credenciales contra UserDetailsService
            //Spring busca el usuario en el UserDetailsService, hashea la contraseña con BCrypt y compara. Si no coincide lanza AuthenticationException
            Authentication authentication = authenticationManager.authenticate(
                //Objeto que encapsula usuario y contraseña para que Spring los valide
                new UsernamePasswordAuthenticationToken(
                    request.username(),
                    request.password()
                )
            );

            //Extrae el rol del usuario autenticado
            String role = authentication.getAuthorities()
                    .iterator().next().getAuthority();

            //Genera el token JWT con usuario y rol
            String token = jwtUtil.generateToken(request.username(), role);

            return ResponseEntity.ok(new LoginResponseDTO(token, request.username(), role));

        } catch (AuthenticationException e) {
            //Si las credenciales son incorrectas Spring lanza esta excepción y devolvemos 401
            return ResponseEntity.status(401).body("Credenciales incorrectas");
        }

    } 

}

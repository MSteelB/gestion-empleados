package com.proyecto.gestionempleados.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Clase para extraer y validar tokens
 * La clase OncePerRequestFilter garantiza que el filtro solo se ejecuta una vez por petición
 * 
 */
@Component
public class JwtFilter extends OncePerRequestFilter{

    private final  JwtUtil jwtUtil;

    public JwtFilter (JwtUtil jwtUtil){
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,  FilterChain filterChain) throws ServletException, IOException{

        //1. Busca la cabecera Authorization
        String authHeader = request.getHeader("Authorization");

        // 2. Si no hay cabecera o no empieza por "Bearer ", deja pasar
        //    Spring Security decidirá si el endpoint requiere auth o no
        if(authHeader == null || ! authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. Extrae el token y quita prefijo
        String token = authHeader.substring(7);

        // 4. Valida el token
        if(jwtUtil.validateToken(token)){
            String username = jwtUtil.extractUsername(token);
            String role = jwtUtil.extractRole(token);

            // 5. Crea el objeto de autentication  y lo registra  en Spring Security 
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                username, 
                null, 
                List.of(new SimpleGrantedAuthority(role))); 

            // Garantizamos que Spring Security sepa quien está logado durante el ciclo de vida de la petición
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 6. Continua con el siguiente filtro
            filterChain.doFilter(request, response);
        }
    }
}

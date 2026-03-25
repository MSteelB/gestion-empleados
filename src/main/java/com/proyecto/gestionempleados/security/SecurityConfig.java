package com.proyecto.gestionempleados.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * ### ¿Qué está pasando aquí?

| Elemento | Por qué está |
|---|---|
| `csrf.disable()` | CSRF es una protección para formularios web con sesión. Con JWT y API REST no aplica |
| `SessionCreationPolicy.STATELESS` | Le dice a Spring que no cree sesiones HTTP. Cada petición es independiente, el estado va en el token |
| `permitAll()` | El endpoint de login y Swagger son públicos, no requieren token |
| `hasAuthority("ROLE_ADMIN")` | Solo los usuarios con ese rol pueden acceder |
| `addFilterBefore` | Registra nuestro `JwtFilter` para que se ejecute antes del filtro de autenticación de Spring |
| `BCryptPasswordEncoder` | Algoritmo estándar para hashear contraseñas. Nunca se guardan en texto plano |
| `InMemoryUserDetailsManager` | Usuarios hardcodeados en memoria para desarrollo. En producción vendrían de BD |

 */
@Configuration
public class SecurityConfig {
    private final  JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter){
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth 
                //ENDPOINTS PUBLICOS
                .requestMatchers("/api/v1/auth/**").permitAll()
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                .requestMatchers("/h2-console/**").permitAll()
                //Solo ADMIN puede crear, actualizar o eliminar
                .requestMatchers(HttpMethod.POST, "/api/v1/empleados/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/v1/empleados/**").hasAuthority("ROLE_ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/v1/empleados/**").hasAuthority("ROLE_ADMIN")
                //Solo usuarios autenticados
                .requestMatchers(HttpMethod.GET, "/api/v1/empleados/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")
                //Cualquier otra peticion requiere autenticacion
                .anyRequest().authenticated()
            ).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        //Necesario para que la consola H2 funcione en iFrame?
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        //Usuario en memoria 
        return new  InMemoryUserDetailsManager(
            User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .authorities("ROLE_ADMIN")
                .build(),
            User.builder()
                .username("user")
                .password(passwordEncoder.encode("user123"))
                .authorities("ROLE_USER")
                .build()
        );
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception{
        return http.getSharedObject(
            org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder.class
        ).build();
    }



/*     
    ---> Solucion en  entornos productivos con BBDD con múltiples usuarios <-----
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

     public UserDetailsServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())  // ya viene hasheado de BD
                .authorities(usuario.getRol())
                .build();
    } */


}

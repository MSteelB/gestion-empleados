package com.proyecto.gestionempleados.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    //Clave que firma el token
    private static final String SECRET = "clave-secreta-muy-larga-para-que-sea-segura-1234567890";
    private static final  long  EXPIRATION_MS = 86400000;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    //Genera TOKEN  JWT para un usuario con un rol, con fecha de emision y expiracion
    public String generateToken(String username, String role){
        return Jwts.builder()
                    .subject(username)
                    .claim("role", role) //añade info extra. Un "claim" es un dato extra en el token
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                    .signWith(getKey())
                    .compact();
    }

    //Descifra el token y extrae al usuario
    public String extractUsername(String token) {
        return Jwts.parser()
            .verifyWith(getKey())
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject();
    }

    //Extrae el rol del token
    public String extractRole(String token) {
        return Jwts.parser()
            .verifyWith(getKey())
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .get("role", String.class);
    }

    //Validar que el token no ha expirado y es correcto 
    public boolean validateToken(String token){
        try {
            Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token);
            return true;
        } catch (Exception e){
            return false;
        }
    }

}

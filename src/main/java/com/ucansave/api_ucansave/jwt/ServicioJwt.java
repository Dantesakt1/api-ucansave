package com.ucansave.api_ucansave.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class ServicioJwt {

    private static final String CLAVE_SECRETA = "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970"; 

    //para CREAR el token 
    public String generarToken(UserDetails detallesUsuario) {
        return Jwts.builder()
                .setSubject(detallesUsuario.getUsername()) // dueño del token (se guarda el email)
                .setIssuedAt(new Date(System.currentTimeMillis())) // fecha creacion
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // expira en 24 horas
                .signWith(obtenerLlaveFirma(), SignatureAlgorithm.HS256) //firma el token con la clave secreta y algoritmo HS256
                .compact(); //convierte todo a un string largo
    }

    // para extraer el usuario (email) de un token que ya existe
    public String obtenerUsuarioDelToken(String token) {
        return obtenerClaim(token, Claims::getSubject);
    }

    // valida si el token pertenece a un usuario y no ha expirado
    public boolean esTokenValido(String token, UserDetails detallesUsuario) {
        final String username = obtenerUsuarioDelToken(token);
        return (username.equals(detallesUsuario.getUsername()) && !esTokenExpirado(token));
    }

    // desencripta el token para leer toda la info
    private Claims obtenerTodosLosClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(obtenerLlaveFirma()) // se usa la llave para abrirlo
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // para sacar un dato específico del token
    public <T> T obtenerClaim(String token, Function<Claims, T> resolverClaims) {
        final Claims claims = obtenerTodosLosClaims(token);
        return resolverClaims.apply(claims);
    }

    // revisa la fecha de vencimiento que trae el token
    private Date obtenerExpiracion(String token) {
        return obtenerClaim(token, Claims::getExpiration);
    }

    // calcula si la fecha de hoy es posterior a la fecha de vencimiento
    private boolean esTokenExpirado(String token) {
        return obtenerExpiracion(token).before(new Date());
    }

    // convierte la CLAVE_SECRETA en un objeto key criptografico usable
    private Key obtenerLlaveFirma() {
        byte[] bytesClave = Decoders.BASE64.decode(CLAVE_SECRETA);
        return Keys.hmacShaKeyFor(bytesClave);
    }
}
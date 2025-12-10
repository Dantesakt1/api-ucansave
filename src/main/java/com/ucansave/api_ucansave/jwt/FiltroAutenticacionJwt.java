package com.ucansave.api_ucansave.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class FiltroAutenticacionJwt extends OncePerRequestFilter {

    private final ServicioJwt servicioJwt;
    private final UserDetailsService servicioDetallesUsuario;

    //  se ejecuta CADA VEZ que alguien pide algo a la api
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        final String token = obtenerTokenDeSolicitud(request);
        final String nombreUsuario;

        //si no hay token se deja pasar la petición tal cual (springsecurity la bloquea)
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        //si hay token se extrae el email (usuario) que viene dentro
        nombreUsuario = servicioJwt.obtenerUsuarioDelToken(token);

        // se verifica que tenga un usuario y que no haya nadie autenticado ya
        if (nombreUsuario != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails detallesUsuario = servicioDetallesUsuario.loadUserByUsername(nombreUsuario);

            // se valida si el token es correcto y pertenece a ese usuario
            if (servicioJwt.esTokenValido(token, detallesUsuario)) {
                UsernamePasswordAuthenticationToken tokenAutenticacion = new UsernamePasswordAuthenticationToken(
                        detallesUsuario,
                        null,
                        detallesUsuario.getAuthorities());

                tokenAutenticacion.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                // para decirle a spring security que ya esta autenticado
                SecurityContextHolder.getContext().setAuthentication(tokenAutenticacion);
            }
        }
        filterChain.doFilter(request, response);
    }

    private String obtenerTokenDeSolicitud(HttpServletRequest request) {
        final String cabeceraAuth = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (StringUtils.hasText(cabeceraAuth) && cabeceraAuth.startsWith("Bearer ")) {
            return cabeceraAuth.substring(7); // Quita la palabra "Bearer " y deja solo el token
        }
        return null;
    }
}
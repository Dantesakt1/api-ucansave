package com.ucansave.api_ucansave.config;

import com.ucansave.api_ucansave.jwt.FiltroAutenticacionJwt;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class ConfiguracionSeguridad {

    private final FiltroAutenticacionJwt filtroJwt;
    private final AuthenticationProvider proveedorAutenticacion;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            // apaga el bloqueo CSRF para que funcionen los POST (Registro/Login)
            .csrf(csrf -> csrf.disable()) 
            
            // 2. Configuración CORS para que React entre
            .cors(cors -> cors.configurationSource(fuenteDeConfiguracionCors()))
            
            // 3. Reglas de acceso
            .authorizeHttpRequests(auth -> {
                //swagger
                auth.requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll();
                // login y registro
                auth.requestMatchers("/auth/**").permitAll();
                
                // ver animales, noticias, etc
                auth.requestMatchers(HttpMethod.GET, "/api/**").permitAll();
                
                // todo lo demás requiere login
                auth.anyRequest().authenticated();
            })
            
            .sessionManagement(gestionSesion ->
                gestionSesion.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(proveedorAutenticacion)
            .addFilterBefore(filtroJwt, UsernamePasswordAuthenticationFilter.class)
            .build();
    }

    @Bean
    public CorsConfigurationSource fuenteDeConfiguracionCors() {
        CorsConfiguration configuracion = new CorsConfiguration();
        configuracion.setAllowedOrigins(List.of("http://localhost:5173")); // Tu React
        configuracion.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuracion.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
        configuracion.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource fuente = new UrlBasedCorsConfigurationSource();
        fuente.registerCorsConfiguration("/**", configuracion);
        return fuente;
    }
}
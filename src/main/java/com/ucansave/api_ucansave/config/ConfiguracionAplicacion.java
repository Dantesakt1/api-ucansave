package com.ucansave.api_ucansave.config;

import com.ucansave.api_ucansave.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class ConfiguracionAplicacion {

    private final UsuarioRepository usuarioRepository;

    //este bean le enseña al springsecutiry como buscar un usuario en la bd
    @Bean
    public UserDetailsService servicioDetallesUsuario() {
        // para buscar al usuario por email en la bd
        return username -> usuarioRepository.findByEmail(username)
        // si lo encuentra lo convierte a un objeto user de springsecurity con rol user
                .map(usuario -> org.springframework.security.core.userdetails.User.builder()
                        .username(usuario.getEmail())
                        .password(usuario.getPasswordHash())
                        .roles("USER") 
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }

    // une la logica de busqueda de usuario con la encriptacion de contraseña
    @Bean
    public AuthenticationProvider proveedorAutenticacion() {
        DaoAuthenticationProvider proveedor = new DaoAuthenticationProvider();
        proveedor.setUserDetailsService(servicioDetallesUsuario()); // usa el buscador
        proveedor.setPasswordEncoder(codificadorContrasena()); // usa el encriptador
        return proveedor;
    }

    // objeto principal que coordina el login
    @Bean
    public AuthenticationManager gestorAutenticacion(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    //para encriptar contraseñas
    @Bean
    public PasswordEncoder codificadorContrasena() {
        return new BCryptPasswordEncoder();
    }
}
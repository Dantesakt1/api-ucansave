package com.ucansave.api_ucansave.controller;

import com.ucansave.api_ucansave.jwt.ServicioJwt;
import com.ucansave.api_ucansave.model.Usuario;
import com.ucansave.api_ucansave.repository.UsuarioRepository;
import com.ucansave.api_ucansave.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ControladorAutenticacion {

    private final AuthenticationManager gestorAutenticacion;
    private final UsuarioService usuarioService;
    private final ServicioJwt servicioJwt;
    private final UserDetailsService servicioDetallesUsuario;
    private final UsuarioRepository usuarioRepository; 

@PostMapping("/iniciar-sesion")
    public ResponseEntity<RespuestaAuth> iniciarSesion(@RequestBody SolicitudLogin solicitud) {
        // valida credenciales
        gestorAutenticacion.authenticate(
            new UsernamePasswordAuthenticationToken(solicitud.getEmail(), solicitud.getPassword())
        );

        // se busca el usuario de la bd (para sacar el nombre)
        Usuario usuarioBD = usuarioRepository.findByEmail(solicitud.getEmail())
                .orElseThrow();

        // se busca el objeto userdetails de seguridad (necesario para generar el token)
        UserDetails userDetails = servicioDetallesUsuario.loadUserByUsername(solicitud.getEmail());

        // se genera el token usando el userdetails
        String token = servicioJwt.generarToken(userDetails);

        // se devuelve el token y el nombre del usuario
        return ResponseEntity.ok(new RespuestaAuth(token, usuarioBD.getNombre(), usuarioBD.getIdUsuario()));
    }

    @PostMapping("/registrar")
    public ResponseEntity<RespuestaAuth> registrar(@RequestBody Usuario solicitud) {
        // se guardael usuario nuevo en la bd (encriptando la contra )
        Usuario usuarioGuardado = usuarioService.saveUsuario(solicitud);
        
        // se genera el token para el usuario registrado
        UserDetails detallesUsuario = servicioDetallesUsuario.loadUserByUsername(usuarioGuardado.getEmail());
        // se genera el token usando el userdetails
        String token = servicioJwt.generarToken(detallesUsuario);

        // se devuelve el token y el nombre del usuario
        return ResponseEntity.ok(new RespuestaAuth(token, usuarioGuardado.getNombre(), usuarioGuardado.getIdUsuario()));    }
}

// clase para recibir los datos de login
@Data
class SolicitudLogin {
    String email;
    String password;
}

// clase para responder al react
@Data
class RespuestaAuth {
    String token;
    String nombre;
    Long idUsuario;

    public RespuestaAuth(String token, String nombre, Long idUsuario) {
        this.token = token;
        this.nombre = nombre;
        this.idUsuario = idUsuario;
    }
}
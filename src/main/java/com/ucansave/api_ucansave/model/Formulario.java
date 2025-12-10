package com.ucansave.api_ucansave.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.OffsetDateTime; // Para TIMESTAMPTZ

@Entity
@Table(name="formulario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Formulario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_formulario")
    private Long idFormulario;

    @Column(name="nombre_completo", nullable = false)
    private String nombreCompleto;

    @Column(name="correo_electronico", nullable = false)
    private String correoElectronico;

    @Column(name="motivacion")
    private String motivacion;

    @Column(name="url_cv")
    private String urlCv;

    @Column(name="fecha_postulacion")
    private OffsetDateTime fechaPostulacion;

    // --- Relación con RangoExperiencia ---
    @ManyToOne
    @JoinColumn(name = "id_rango_experiencia", nullable = false)
    private RangoExperiencia rangoExperiencia;

    // --- Relación con EstadoFormulario ---
    @ManyToOne
    @JoinColumn(name = "id_estado_formulario", nullable = false)
    private EstadoFormulario estadoFormulario;
}
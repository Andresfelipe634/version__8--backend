package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "registro_enfermedades")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroEnfermedades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "enfermedad_nombre")
    private String enfermedadNombre;
    @Column(name = "fecha_deteccion")
    private LocalDate fechaDeteccion;
    @Column(name = "severidad")
    private String severidad;
    @Column(name = "requiere_aislamiento")
    private Boolean requiereAislamiento;
    @Column(name = "signos_clinicos")
    private String signosClinicos;
    @Column(name = "reportado_por_id")
    private Long reportadoPorId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

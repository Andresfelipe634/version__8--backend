package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "prestamo_reproductores")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrestamoReproductores {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "toro_id")
    private Long toroId;
    @Column(name = "modalidad_prestamo")
    private String modalidadPrestamo;
    @Column(name = "numero_hembras_aprox")
    private Integer numeroHembrasAprox;
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;
    @Column(name = "guia_movilizacion")
    private String guiaMovilizacion;
    @Column(name = "condiciones_acordadas")
    private String condicionesAcordadas;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

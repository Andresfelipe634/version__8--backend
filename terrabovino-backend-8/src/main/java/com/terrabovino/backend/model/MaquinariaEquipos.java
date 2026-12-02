package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "maquinaria_equipos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaquinariaEquipos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "nombre_equipo")
    private String nombreEquipo;
    @Column(name = "marca_modelo")
    private String marcaModelo;
    @Column(name = "numero_serie")
    private String numeroSerie;
    @Column(name = "fecha_adquisicion")
    private LocalDate fechaAdquisicion;
    @Column(name = "estado_operativo")
    private String estadoOperativo;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

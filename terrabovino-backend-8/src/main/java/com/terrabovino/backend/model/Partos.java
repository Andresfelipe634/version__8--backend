package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "partos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Partos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "hembra_id")
    private Long hembraId;
    @Column(name = "fecha_parto")
    private LocalDate fechaParto;
    @Column(name = "tipo_parto")
    private String tipoParto;
    @Column(name = "numero_crias")
    private Integer numeroCrias;
    @Column(name = "condicion_madre")
    private String condicionMadre;
    @Column(name = "asistencia_veterinaria")
    private Boolean asistenciaVeterinaria;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "potreros")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Potreros {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "codigo_potrero")
    private String codigoPotrero;
    @Column(name = "area_hectareas")
    private BigDecimal areaHectareas;
    @Column(name = "tipo_pasto")
    private String tipoPasto;
    @Column(name = "capacidad_bovinos")
    private Integer capacidadBovinos;
    @Column(name = "estado")
    private String estado;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

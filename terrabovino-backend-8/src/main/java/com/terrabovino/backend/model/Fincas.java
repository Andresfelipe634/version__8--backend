package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fincas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Fincas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "municipio")
    private String municipio;
    @Column(name = "area_hectareas")
    private BigDecimal areaHectareas;
    @Column(name = "proposito")
    private String proposito;
    @Column(name = "responsable")
    private String responsable;
    @Column(name = "estado")
    private String estado;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

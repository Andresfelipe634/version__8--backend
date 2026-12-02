package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pesajes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pesajes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "fecha_pesaje")
    private LocalDate fechaPesaje;
    @Column(name = "peso_kg")
    private BigDecimal pesoKg;
    @Column(name = "ganancia_diaria_kg")
    private BigDecimal gananciaDiariaKg;
    @Column(name = "condicion_corporal")
    private BigDecimal condicionCorporal;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

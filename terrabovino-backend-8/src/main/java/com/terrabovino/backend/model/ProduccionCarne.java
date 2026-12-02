package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "produccion_carne")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduccionCarne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "fecha_evaluacion")
    private LocalDate fechaEvaluacion;
    @Column(name = "peso_actual_kg")
    private BigDecimal pesoActualKg;
    @Column(name = "peso_objetivo_kg")
    private BigDecimal pesoObjetivoKg;
    @Column(name = "ganancia_media_diaria_g")
    private BigDecimal gananciaMediaDiariaG;
    @Column(name = "rendimiento_canal_estimado_pct")
    private BigDecimal rendimientoCanalEstimadoPct;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "seguimiento_crecimiento")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SeguimientoCrecimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "fecha_evaluacion")
    private LocalDate fechaEvaluacion;
    @Column(name = "altura_cruz_cm")
    private BigDecimal alturaCruzCm;
    @Column(name = "perimetro_toracico_cm")
    private BigDecimal perimetroToracicoCm;
    @Column(name = "peso_estimado_kg")
    private BigDecimal pesoEstimadoKg;
    @Column(name = "evaluador_id")
    private Long evaluadorId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

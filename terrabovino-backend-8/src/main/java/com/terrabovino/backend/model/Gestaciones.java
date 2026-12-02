package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "gestaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Gestaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "hembra_id")
    private Long hembraId;
    @Column(name = "fecha_confirmacion")
    private LocalDate fechaConfirmacion;
    @Column(name = "metodo_diagnostico")
    private String metodoDiagnostico;
    @Column(name = "dias_gestacion_estimados")
    private Integer diasGestacionEstimados;
    @Column(name = "fecha_probable_parto")
    private LocalDate fechaProbableParto;
    @Column(name = "veterinario_id")
    private Long veterinarioId;
    @Column(name = "estado_gestacion")
    private String estadoGestacion;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

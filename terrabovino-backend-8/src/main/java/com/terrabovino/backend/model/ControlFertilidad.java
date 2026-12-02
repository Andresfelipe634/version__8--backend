package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "control_fertilidad")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ControlFertilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "hembra_id")
    private Long hembraId;
    @Column(name = "fecha_evaluacion")
    private LocalDate fechaEvaluacion;
    @Column(name = "condicion_uterina")
    private String condicionUterina;
    @Column(name = "estado_ovario")
    private String estadoOvario;
    @Column(name = "apta_reproduccion")
    private Boolean aptaReproduccion;
    @Column(name = "veterinario_id")
    private Long veterinarioId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

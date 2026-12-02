package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tratamientos_medicos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TratamientosMedicos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "diagnostico")
    private String diagnostico;
    @Column(name = "insumo_medicamento_id")
    private Long insumoMedicamentoId;
    @Column(name = "dosis")
    private String dosis;
    @Column(name = "duracion_dias")
    private Integer duracionDias;
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    @Column(name = "dias_retiro_leche")
    private Integer diasRetiroLeche;
    @Column(name = "dias_retiro_carne")
    private Integer diasRetiroCarne;
    @Column(name = "veterinario_id")
    private Long veterinarioId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

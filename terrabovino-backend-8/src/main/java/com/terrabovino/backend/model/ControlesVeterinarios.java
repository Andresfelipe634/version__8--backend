package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "controles_veterinarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ControlesVeterinarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "fecha_control")
    private LocalDate fechaControl;
    @Column(name = "tipo_control")
    private String tipoControl;
    @Column(name = "hallazgos_clinicos")
    private String hallazgosClinicos;
    @Column(name = "recomendaciones")
    private String recomendaciones;
    @Column(name = "veterinario_id")
    private Long veterinarioId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "vacunaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vacunaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "biologico_vacuna")
    private String biologicoVacuna;
    @Column(name = "lote_vacuna")
    private String loteVacuna;
    @Column(name = "dosis_ml")
    private BigDecimal dosisMl;
    @Column(name = "fecha_aplicacion")
    private LocalDate fechaAplicacion;
    @Column(name = "fecha_refuerzo")
    private LocalDate fechaRefuerzo;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

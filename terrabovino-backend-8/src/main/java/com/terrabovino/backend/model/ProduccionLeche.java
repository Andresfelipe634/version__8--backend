package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "produccion_leche")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProduccionLeche {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "fecha_ordeno")
    private LocalDate fechaOrdeno;
    @Column(name = "litros_manana")
    private BigDecimal litrosManana;
    @Column(name = "litros_tarde")
    private BigDecimal litrosTarde;
    @Column(name = "litros_total")
    private BigDecimal litrosTotal;
    @Column(name = "grasa_porcentaje")
    private BigDecimal grasaPorcentaje;
    @Column(name = "proteina_porcentaje")
    private BigDecimal proteinaPorcentaje;
    @Column(name = "conteo_celulas_somaticas")
    private Integer conteoCelulasSomaticas;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

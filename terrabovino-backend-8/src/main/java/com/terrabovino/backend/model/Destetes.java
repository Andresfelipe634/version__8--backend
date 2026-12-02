package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "destetes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Destetes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "madre_id")
    private Long madreId;
    @Column(name = "fecha_destete")
    private LocalDate fechaDestete;
    @Column(name = "peso_destete_kg")
    private BigDecimal pesoDesteteKg;
    @Column(name = "edad_meses")
    private Integer edadMeses;
    @Column(name = "lote_destino_id")
    private Long loteDestinoId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

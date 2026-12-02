package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "nacimientos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Nacimientos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "parto_id")
    private Long partoId;
    @Column(name = "cria_bovino_id")
    private Long criaBovinoId;
    @Column(name = "sexo_cria")
    private String sexoCria;
    @Column(name = "peso_nacimiento_kg")
    private BigDecimal pesoNacimientoKg;
    @Column(name = "vigor_cria")
    private String vigorCria;
    @Column(name = "estado_cria")
    private String estadoCria;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

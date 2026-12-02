package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "aplicacion_vitaminas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AplicacionVitaminas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "producto_vitamina")
    private String productoVitamina;
    @Column(name = "dosis_ml")
    private BigDecimal dosisMl;
    @Column(name = "fecha_aplicacion")
    private LocalDate fechaAplicacion;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

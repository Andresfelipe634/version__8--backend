package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "desparasitaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Desparasitaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "producto")
    private String producto;
    @Column(name = "dosis_ml")
    private BigDecimal dosisMl;
    @Column(name = "via_administracion")
    private String viaAdministracion;
    @Column(name = "fecha_aplicacion")
    private LocalDate fechaAplicacion;
    @Column(name = "proxima_fecha")
    private LocalDate proximaFecha;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

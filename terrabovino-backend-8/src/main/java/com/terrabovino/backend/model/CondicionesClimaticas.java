package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "condiciones_climaticas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CondicionesClimaticas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;
    @Column(name = "temperatura_c")
    private BigDecimal temperaturaC;
    @Column(name = "precipitacion_mm")
    private BigDecimal precipitacionMm;
    @Column(name = "humedad_relativa_pct")
    private BigDecimal humedadRelativaPct;
    @Column(name = "velocidad_viento_kmh")
    private BigDecimal velocidadVientoKmh;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

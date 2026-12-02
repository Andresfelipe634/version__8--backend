package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "analisis_laboratorio")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalisisLaboratorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "tipo_analisis")
    private String tipoAnalisis;
    @Column(name = "fecha_muestreo")
    private LocalDate fechaMuestreo;
    @Column(name = "laboratorio_nombre")
    private String laboratorioNombre;
    @Column(name = "resultado_diagnostico")
    private String resultadoDiagnostico;
    @Column(name = "archivo_resultado_url")
    private String archivoResultadoUrl;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

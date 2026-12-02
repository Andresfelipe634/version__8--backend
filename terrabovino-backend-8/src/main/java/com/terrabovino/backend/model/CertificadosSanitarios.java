package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "certificados_sanitarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificadosSanitarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "numero_certificado")
    private String numeroCertificado;
    @Column(name = "entidad_emisora")
    private String entidadEmisora;
    @Column(name = "fecha_emision")
    private LocalDate fechaEmision;
    @Column(name = "fecha_vencimiento")
    private LocalDate fechaVencimiento;
    @Column(name = "finalidad")
    private String finalidad;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

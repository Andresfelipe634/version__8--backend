package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditoria_sistema")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditoriaSistema {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "usuario_id")
    private Long usuarioId;
    @Column(name = "fecha_hora")
    private LocalDateTime fechaHora;
    @Column(name = "evento")
    private String evento;
    @Column(name = "modulo")
    private String modulo;
    @Column(name = "origen_ip")
    private String origenIp;
    @Column(name = "detalles")
    private String detalles;
}

package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "centro_notificaciones")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CentroNotificaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "usuario_id")
    private Long usuarioId;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "mensaje")
    private String mensaje;
    @Column(name = "tipo_alerta")
    private String tipoAlerta;
    @Column(name = "leida")
    private Boolean leida;
    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

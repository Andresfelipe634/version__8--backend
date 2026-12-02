package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sesiones_activas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SesionesActivas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "usuario_id")
    private Long usuarioId;
    @Column(name = "ip_origen")
    private String ipOrigen;
    @Column(name = "dispositivo_navegador")
    private String dispositivoNavegador;
    @Column(name = "fecha_inicio_sesion")
    private LocalDateTime fechaInicioSesion;
    @Column(name = "ultima_actividad")
    private LocalDateTime ultimaActividad;
    @Column(name = "estado_sesion")
    private String estadoSesion;
}

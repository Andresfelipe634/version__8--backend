package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "eventos_calendario")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventosCalendario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "tipo_evento")
    private String tipoEvento;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "fecha_evento")
    private LocalDateTime fechaEvento;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "estado_recordatorio")
    private String estadoRecordatorio;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

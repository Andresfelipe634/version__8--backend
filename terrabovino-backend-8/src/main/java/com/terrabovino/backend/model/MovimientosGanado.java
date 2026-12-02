package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimientos_ganado")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovimientosGanado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "tipo_movimiento")
    private String tipoMovimiento;
    @Column(name = "potrero_origen_id")
    private Long potreroOrigenId;
    @Column(name = "potrero_destino_id")
    private Long potreroDestinoId;
    @Column(name = "lote_origen_id")
    private Long loteOrigenId;
    @Column(name = "lote_destino_id")
    private Long loteDestinoId;
    @Column(name = "fecha_movimiento")
    private LocalDateTime fechaMovimiento;
    @Column(name = "motivo")
    private String motivo;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

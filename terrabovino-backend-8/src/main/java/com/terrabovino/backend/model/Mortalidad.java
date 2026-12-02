package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "mortalidad")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Mortalidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "fecha_muerte")
    private LocalDate fechaMuerte;
    @Column(name = "causa_principal")
    private String causaPrincipal;
    @Column(name = "diagnostico_veterinario")
    private String diagnosticoVeterinario;
    @Column(name = "acta_disposicion_url")
    private String actaDisposicionUrl;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}

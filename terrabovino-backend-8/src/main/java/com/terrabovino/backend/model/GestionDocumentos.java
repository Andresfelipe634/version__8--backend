package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "gestion_documentos")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GestionDocumentos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "finca_id")
    private Long fincaId;
    @Column(name = "titulo_documento")
    private String tituloDocumento;
    @Column(name = "categoria")
    private String categoria;
    @Column(name = "archivo_url")
    private String archivoUrl;
    @Column(name = "fecha_carga")
    private LocalDateTime fechaCarga;
    @Column(name = "subido_por_id")
    private Long subidoPorId;
}

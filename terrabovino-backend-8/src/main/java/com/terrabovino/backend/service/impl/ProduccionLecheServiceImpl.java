package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.ProduccionLecheRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionLecheResponseDTO;
import com.terrabovino.backend.model.ProduccionLeche;
import com.terrabovino.backend.repository.ProduccionLecheRepository;
import com.terrabovino.backend.service.ProduccionLecheService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProduccionLecheServiceImpl implements ProduccionLecheService {

    private final ProduccionLecheRepository produccionLecheRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProduccionLecheResponseDTO> obtenerTodas() {
        return produccionLecheRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProduccionLecheResponseDTO> obtenerPorBovino(Long bovinoId) {
        return produccionLecheRepository.findByBovinoId(bovinoId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProduccionLecheResponseDTO registrarProduccion(ProduccionLecheRequestDTO request) {
        BigDecimal m = request.getLitrosManana() != null ? request.getLitrosManana() : BigDecimal.ZERO;
        BigDecimal t = request.getLitrosTarde() != null ? request.getLitrosTarde() : BigDecimal.ZERO;
        BigDecimal total = request.getLitrosTotal() != null ? request.getLitrosTotal() : m.add(t);

        ProduccionLeche produccion = ProduccionLeche.builder()
                .bovinoId(request.getBovinoId())
                .fechaPesaje(request.getFechaPesaje())
                .litrosManana(m)
                .litrosTarde(t)
                .litrosTotal(total)
                .calidadObservaciones(request.getCalidadObservaciones())
                .createdAt(LocalDateTime.now())
                .build();

        return convertirAResponseDTO(produccionLecheRepository.save(produccion));
    }

    private ProduccionLecheResponseDTO convertirAResponseDTO(ProduccionLeche p) {
        return ProduccionLecheResponseDTO.builder()
                .id(p.getId())
                .bovinoId(p.getBovinoId())
                .fechaPesaje(p.getFechaPesaje())
                .litrosManana(p.getLitrosManana())
                .litrosTarde(p.getLitrosTarde())
                .litrosTotal(p.getLitrosTotal())
                .calidadObservaciones(p.getCalidadObservaciones())
                .createdAt(p.getCreatedAt())
                .build();
    }
}

package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.BovinoRequestDTO;
import com.terrabovino.backend.dto.response.BovinoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.repository.BovinoRepository;
import com.terrabovino.backend.service.BovinoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BovinoServiceImpl implements BovinoService {

    private final BovinoRepository bovinoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<BovinoResponseDTO> obtenerTodos() {
        return bovinoRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BovinoResponseDTO> obtenerPorFinca(Long fincaId) {
        return bovinoRepository.findByFincaId(fincaId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BovinoResponseDTO obtenerPorId(Long id) {
        Bovino bovino = bovinoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bovino no encontrado con ID: " + id));
        return convertirAResponseDTO(bovino);
    }

    @Override
    public BovinoResponseDTO guardar(BovinoRequestDTO request) {
        Bovino bovino = Bovino.builder()
                .fincaId(request.getFincaId())
                .loteId(request.getLoteId())
                .potreroId(request.getPotreroId())
                .numeroArete(request.getNumeroArete())
                .nombre(request.getNombre())
                .sexo(request.getSexo())
                .raza(request.getRaza())
                .fechaNacimiento(request.getFechaNacimiento())
                .pesoNacimientoKg(request.getPesoNacimientoKg())
                .proposito(request.getProposito())
                .estadoSalud(request.getEstadoSalud() != null ? request.getEstadoSalud() : "Saludable")
                .estadoProductivo(request.getEstadoProductivo())
                .fotoUrl(request.getFotoUrl())
                .observaciones(request.getObservaciones())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return convertirAResponseDTO(bovinoRepository.save(bovino));
    }

    @Override
    public BovinoResponseDTO actualizar(Long id, BovinoRequestDTO request) {
        Bovino bovino = bovinoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bovino no encontrado con ID: " + id));
        bovino.setFincaId(request.getFincaId());
        bovino.setLoteId(request.getLoteId());
        bovino.setPotreroId(request.getPotreroId());
        bovino.setNumeroArete(request.getNumeroArete());
        bovino.setNombre(request.getNombre());
        bovino.setSexo(request.getSexo());
        bovino.setRaza(request.getRaza());
        bovino.setFechaNacimiento(request.getFechaNacimiento());
        bovino.setPesoNacimientoKg(request.getPesoNacimientoKg());
        bovino.setProposito(request.getProposito());
        if (request.getEstadoSalud() != null) bovino.setEstadoSalud(request.getEstadoSalud());
        if (request.getEstadoProductivo() != null) bovino.setEstadoProductivo(request.getEstadoProductivo());
        bovino.setFotoUrl(request.getFotoUrl());
        bovino.setObservaciones(request.getObservaciones());
        bovino.setUpdatedAt(LocalDateTime.now());
        return convertirAResponseDTO(bovinoRepository.save(bovino));
    }

    @Override
    public void eliminar(Long id) {
        if (!bovinoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Bovino no encontrado con ID: " + id);
        }
        bovinoRepository.deleteById(id);
    }

    private BovinoResponseDTO convertirAResponseDTO(Bovino b) {
        return BovinoResponseDTO.builder()
                .id(b.getId())
                .fincaId(b.getFincaId())
                .loteId(b.getLoteId())
                .potreroId(b.getPotreroId())
                .numeroArete(b.getNumeroArete())
                .nombre(b.getNombre())
                .sexo(b.getSexo())
                .raza(b.getRaza())
                .fechaNacimiento(b.getFechaNacimiento())
                .pesoNacimientoKg(b.getPesoNacimientoKg())
                .proposito(b.getProposito())
                .estadoSalud(b.getEstadoSalud())
                .estadoProductivo(b.getEstadoProductivo())
                .fotoUrl(b.getFotoUrl())
                .observaciones(b.getObservaciones())
                .createdAt(b.getCreatedAt())
                .updatedAt(b.getUpdatedAt())
                .build();
    }
}

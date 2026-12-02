package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.LoteRequestDTO;
import com.terrabovino.backend.dto.response.LoteResponseDTO;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.repository.LoteRepository;
import com.terrabovino.backend.service.LoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class LoteServiceImpl implements LoteService {

    private final LoteRepository loteRepository;

    @Override
    @Transactional(readOnly = true)
    public List<LoteResponseDTO> obtenerTodos() {
        return loteRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoteResponseDTO> obtenerPorFinca(Long fincaId) {
        return loteRepository.findByFincaId(fincaId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LoteResponseDTO crear(LoteRequestDTO request) {
        Lote l = Lote.builder()
                .fincaId(request.getFincaId())
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .proposito(request.getProposito())
                .build();
        return convertirAResponseDTO(loteRepository.save(l));
    }

    private LoteResponseDTO convertirAResponseDTO(Lote l) {
        return LoteResponseDTO.builder()
                .id(l.getId())
                .fincaId(l.getFincaId())
                .nombre(l.getNombre())
                .descripcion(l.getDescripcion())
                .proposito(l.getProposito())
                .build();
    }
}

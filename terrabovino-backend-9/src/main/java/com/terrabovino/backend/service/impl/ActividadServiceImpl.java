package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.ActividadRequestDTO;
import com.terrabovino.backend.dto.response.ActividadResponseDTO;
import com.terrabovino.backend.model.Actividad;
import com.terrabovino.backend.repository.ActividadRepository;
import com.terrabovino.backend.service.ActividadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ActividadServiceImpl implements ActividadService {

    private final ActividadRepository actividadRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ActividadResponseDTO> obtenerTodas() {
        return actividadRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActividadResponseDTO> obtenerPorFinca(Long fincaId) {
        return actividadRepository.findByFincaId(fincaId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ActividadResponseDTO crear(ActividadRequestDTO request) {
        Actividad actividad = Actividad.builder()
                .fincaId(request.getFincaId())
                .titulo(request.getTitulo())
                .descripcion(request.getDescripcion())
                .tipoActividad(request.getTipoActividad())
                .fechaProgramada(request.getFechaProgramada())
                .estado(request.getEstado() != null ? request.getEstado() : "Pendiente")
                .prioridad(request.getPrioridad() != null ? request.getPrioridad() : "Media")
                .responsable(request.getResponsable())
                .build();
        return convertirAResponseDTO(actividadRepository.save(actividad));
    }

    private ActividadResponseDTO convertirAResponseDTO(Actividad a) {
        return ActividadResponseDTO.builder()
                .id(a.getId())
                .fincaId(a.getFincaId())
                .titulo(a.getTitulo())
                .descripcion(a.getDescripcion())
                .tipoActividad(a.getTipoActividad())
                .fechaProgramada(a.getFechaProgramada())
                .estado(a.getEstado())
                .prioridad(a.getPrioridad())
                .responsable(a.getResponsable())
                .build();
    }
}

package com.leroy.sistemas.examenbackend.service;

import com.leroy.sistemas.examenbackend.dto.HistoriaClinicaDTO;
import com.leroy.sistemas.examenbackend.entity.HistoriaClinica;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface HistoriaClinicaService {

    List<HistoriaClinicaDTO> listarTodas();

    Optional<HistoriaClinicaDTO> buscarPorId(Long id);

    HistoriaClinicaDTO crear(HistoriaClinicaDTO historiaDTO);

    HistoriaClinicaDTO actualizar(Long id, HistoriaClinicaDTO historiaDTO);

    void eliminar(Long id);

    List<HistoriaClinicaDTO> buscarPorPaciente(String pacienteDni);

    List<HistoriaClinicaDTO> buscarPorMedico(String medicoCmp);

    List<HistoriaClinicaDTO> buscarPorFechas(LocalDateTime fechaInicio, LocalDateTime fechaFin);

    List<HistoriaClinicaDTO> buscarHistoriasClinicas(String filtro);

    Long contarHistoriasPorPaciente(String pacienteDni);
}

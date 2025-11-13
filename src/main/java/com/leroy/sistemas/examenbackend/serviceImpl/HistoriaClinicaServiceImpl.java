package com.leroy.sistemas.examenbackend.serviceImpl;

import com.leroy.sistemas.examenbackend.dto.HistoriaClinicaDTO;
import com.leroy.sistemas.examenbackend.entity.HistoriaClinica;
import com.leroy.sistemas.examenbackend.entity.Medico;
import com.leroy.sistemas.examenbackend.entity.Paciente;
import com.leroy.sistemas.examenbackend.repository.HistoriaClinicaRepository;
import com.leroy.sistemas.examenbackend.repository.MedicoRepository;
import com.leroy.sistemas.examenbackend.repository.PacienteRepository;
import com.leroy.sistemas.examenbackend.service.HistoriaClinicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class HistoriaClinicaServiceImpl implements HistoriaClinicaService {

    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> listarTodas() {
        return historiaClinicaRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HistoriaClinicaDTO> buscarPorId(Long id) {
        return historiaClinicaRepository.findById(id)
                .map(this::convertirADTO);
    }

    @Override
    public HistoriaClinicaDTO crear(HistoriaClinicaDTO historiaDTO) {
        Paciente paciente = pacienteRepository.findById(historiaDTO.getPacienteDni())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con DNI: " + historiaDTO.getPacienteDni()));

        Medico medico = medicoRepository.findById(historiaDTO.getMedicoCmp())
                .orElseThrow(() -> new RuntimeException("Médico no encontrado con CMP: " + historiaDTO.getMedicoCmp()));

        HistoriaClinica historia = new HistoriaClinica();
        historia.setPaciente(paciente);
        historia.setMedico(medico);
        historia.setHistFechaAtencion(historiaDTO.getHistFechaAtencion() != null
                ? historiaDTO.getHistFechaAtencion()
                : LocalDateTime.now());
        historia.setHistDiagnostico(historiaDTO.getHistDiagnostico());
        historia.setHistAnalisis(historiaDTO.getHistAnalisis());
        historia.setHistTratamiento(historiaDTO.getHistTratamiento());

        HistoriaClinica historiaGuardada = historiaClinicaRepository.save(historia);
        return convertirADTO(historiaGuardada);
    }

    @Override
    public HistoriaClinicaDTO actualizar(Long id, HistoriaClinicaDTO historiaDTO) {
        HistoriaClinica historia = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Historia clínica no encontrada con ID: " + id));

        // Verificar si se cambió el paciente o médico
        if (!historia.getPaciente().getPacDni().equals(historiaDTO.getPacienteDni())) {
            Paciente paciente = pacienteRepository.findById(historiaDTO.getPacienteDni())
                    .orElseThrow(() -> new RuntimeException("Paciente no encontrado con DNI: " + historiaDTO.getPacienteDni()));
            historia.setPaciente(paciente);
        }

        if (!historia.getMedico().getMedCmp().equals(historiaDTO.getMedicoCmp())) {
            Medico medico = medicoRepository.findById(historiaDTO.getMedicoCmp())
                    .orElseThrow(() -> new RuntimeException("Médico no encontrado con CMP: " + historiaDTO.getMedicoCmp()));
            historia.setMedico(medico);
        }

        historia.setHistFechaAtencion(historiaDTO.getHistFechaAtencion());
        historia.setHistDiagnostico(historiaDTO.getHistDiagnostico());
        historia.setHistAnalisis(historiaDTO.getHistAnalisis());
        historia.setHistTratamiento(historiaDTO.getHistTratamiento());

        HistoriaClinica historiaActualizada = historiaClinicaRepository.save(historia);
        return convertirADTO(historiaActualizada);
    }

    @Override
    public void eliminar(Long id) {
        if (!historiaClinicaRepository.existsById(id)) {
            throw new RuntimeException("Historia clínica no encontrada con ID: " + id);
        }
        historiaClinicaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> buscarPorPaciente(String pacienteDni) {
        return historiaClinicaRepository.findByPaciente_PacDniOrderByHistFechaAtencionDesc(pacienteDni).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> buscarPorMedico(String medicoCmp) {
        return historiaClinicaRepository.findByMedico_MedCmpOrderByHistFechaAtencionDesc(medicoCmp).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> buscarPorFechas(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return historiaClinicaRepository.findByFechaAtencionBetween(fechaInicio, fechaFin).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> buscarHistoriasClinicas(String filtro) {
        if (filtro == null || filtro.trim().isEmpty()) {
            return listarTodas();
        }
        return historiaClinicaRepository.buscarHistoriasClinicas(filtro.trim()).stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Long contarHistoriasPorPaciente(String pacienteDni) {
        return historiaClinicaRepository.countByPacienteDni(pacienteDni);
    }

    private HistoriaClinicaDTO convertirADTO(HistoriaClinica historia) {
        HistoriaClinicaDTO dto = new HistoriaClinicaDTO();
        dto.setHistId(historia.getHistId());
        dto.setPacienteDni(historia.getPaciente().getPacDni());
        dto.setMedicoCmp(historia.getMedico().getMedCmp());
        dto.setHistFechaAtencion(historia.getHistFechaAtencion());
        dto.setHistDiagnostico(historia.getHistDiagnostico());
        dto.setHistAnalisis(historia.getHistAnalisis());
        dto.setHistTratamiento(historia.getHistTratamiento());

        // Información adicional para la respuesta
        dto.setPacienteNombre(historia.getPaciente().getPacNombre());
        dto.setPacienteApellidos(historia.getPaciente().getPacApellidoPaterno() + " " +
                                historia.getPaciente().getPacApellidoMaterno());
        dto.setMedicoNombre(historia.getMedico().getMedNombre());
        dto.setMedicoApellidos(historia.getMedico().getMedApellidos());
        dto.setMedicoEspecialidad(historia.getMedico().getEspeNombre());

        return dto;
    }
}

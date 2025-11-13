package com.leroy.sistemas.examenbackend.serviceImpl;

import com.leroy.sistemas.examenbackend.dto.PacienteDTO;
import com.leroy.sistemas.examenbackend.entity.Paciente;
import com.leroy.sistemas.examenbackend.repository.PacienteRepository;
import com.leroy.sistemas.examenbackend.service.PacienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Paciente> buscarPorDni(String dni) {
        return pacienteRepository.findById(dni);
    }

    @Override
    public Paciente crear(PacienteDTO pacienteDTO) {
        if (pacienteRepository.existsByPacDni(pacienteDTO.getPacDni())) {
            throw new DataIntegrityViolationException("Ya existe un paciente con el DNI: " + pacienteDTO.getPacDni());
        }

        Paciente paciente = new Paciente();
        paciente.setPacDni(pacienteDTO.getPacDni());
        paciente.setPacNombre(pacienteDTO.getPacNombre());
        paciente.setPacApellidoPaterno(pacienteDTO.getPacApellidoPaterno());
        paciente.setPacApellidoMaterno(pacienteDTO.getPacApellidoMaterno());
        paciente.setPacDireccion(pacienteDTO.getPacDireccion());
        paciente.setPacTelefono(pacienteDTO.getPacTelefono());

        return pacienteRepository.save(paciente);
    }

    @Override
    public Paciente actualizar(String dni, PacienteDTO pacienteDTO) {
        Paciente paciente = pacienteRepository.findById(dni)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con DNI: " + dni));

        // No permitir cambiar el DNI
        paciente.setPacNombre(pacienteDTO.getPacNombre());
        paciente.setPacApellidoPaterno(pacienteDTO.getPacApellidoPaterno());
        paciente.setPacApellidoMaterno(pacienteDTO.getPacApellidoMaterno());
        paciente.setPacDireccion(pacienteDTO.getPacDireccion());
        paciente.setPacTelefono(pacienteDTO.getPacTelefono());

        return pacienteRepository.save(paciente);
    }

    @Override
    public void eliminar(String dni) {
        if (!pacienteRepository.existsById(dni)) {
            throw new RuntimeException("Paciente no encontrado con DNI: " + dni);
        }
        pacienteRepository.deleteById(dni);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Paciente> buscarPacientes(String filtro) {
        if (filtro == null || filtro.trim().isEmpty()) {
            return pacienteRepository.findAll();
        }
        return pacienteRepository.buscarPacientes(filtro.trim());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorDni(String dni) {
        return pacienteRepository.existsByPacDni(dni);
    }
}

package com.leroy.sistemas.examenbackend.serviceImpl;

import com.leroy.sistemas.examenbackend.dto.MedicoDTO;
import com.leroy.sistemas.examenbackend.entity.Medico;
import com.leroy.sistemas.examenbackend.repository.MedicoRepository;
import com.leroy.sistemas.examenbackend.service.MedicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository medicoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Medico> buscarPorCmp(String cmp) {
        return medicoRepository.findById(cmp);
    }

    @Override
    public Medico crear(MedicoDTO medicoDTO) {
        if (medicoRepository.existsByMedCmp(medicoDTO.getMedCmp())) {
            throw new DataIntegrityViolationException("Ya existe un médico con el CMP: " + medicoDTO.getMedCmp());
        }

        Medico medico = new Medico();
        medico.setMedCmp(medicoDTO.getMedCmp());
        medico.setMedNombre(medicoDTO.getMedNombre());
        medico.setMedApellidos(medicoDTO.getMedApellidos());
        medico.setEspeNombre(medicoDTO.getEspeNombre());

        return medicoRepository.save(medico);
    }

    @Override
    public Medico actualizar(String cmp, MedicoDTO medicoDTO) {
        Medico medico = medicoRepository.findById(cmp)
                .orElseThrow(() -> new RuntimeException("Médico no encontrado con CMP: " + cmp));

        // No permitir cambiar el CMP
        medico.setMedNombre(medicoDTO.getMedNombre());
        medico.setMedApellidos(medicoDTO.getMedApellidos());
        medico.setEspeNombre(medicoDTO.getEspeNombre());

        return medicoRepository.save(medico);
    }

    @Override
    public void eliminar(String cmp) {
        if (!medicoRepository.existsById(cmp)) {
            throw new RuntimeException("Médico no encontrado con CMP: " + cmp);
        }
        medicoRepository.deleteById(cmp);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medico> buscarPorEspecialidad(String especialidad) {
        return medicoRepository.findByEspeNombreContainingIgnoreCase(especialidad);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medico> buscarMedicos(String filtro) {
        if (filtro == null || filtro.trim().isEmpty()) {
            return medicoRepository.findAll();
        }
        return medicoRepository.buscarMedicos(filtro.trim());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existePorCmp(String cmp) {
        return medicoRepository.existsByMedCmp(cmp);
    }
}

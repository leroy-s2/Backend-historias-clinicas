package com.leroy.sistemas.examenbackend.service;

import com.leroy.sistemas.examenbackend.dto.MedicoDTO;
import com.leroy.sistemas.examenbackend.entity.Medico;

import java.util.List;
import java.util.Optional;

public interface MedicoService {

    List<Medico> listarTodos();

    Optional<Medico> buscarPorCmp(String cmp);

    Medico crear(MedicoDTO medicoDTO);

    Medico actualizar(String cmp, MedicoDTO medicoDTO);

    void eliminar(String cmp);

    List<Medico> buscarPorEspecialidad(String especialidad);

    List<Medico> buscarMedicos(String filtro);

    boolean existePorCmp(String cmp);
}

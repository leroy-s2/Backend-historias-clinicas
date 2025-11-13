package com.leroy.sistemas.examenbackend.service;

import com.leroy.sistemas.examenbackend.dto.PacienteDTO;
import com.leroy.sistemas.examenbackend.entity.Paciente;

import java.util.List;
import java.util.Optional;

public interface PacienteService {

    List<Paciente> listarTodos();

    Optional<Paciente> buscarPorDni(String dni);

    Paciente crear(PacienteDTO pacienteDTO);

    Paciente actualizar(String dni, PacienteDTO pacienteDTO);

    void eliminar(String dni);

    List<Paciente> buscarPacientes(String filtro);

    boolean existePorDni(String dni);
}

package com.leroy.sistemas.examenbackend.repository;

import com.leroy.sistemas.examenbackend.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, String> {

    @Query("SELECT p FROM Paciente p WHERE " +
           "LOWER(p.pacNombre) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "LOWER(p.pacApellidoPaterno) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "LOWER(p.pacApellidoMaterno) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "p.pacDni LIKE CONCAT('%', :filtro, '%')")
    List<Paciente> buscarPacientes(@Param("filtro") String filtro);

    boolean existsByPacDni(String pacDni);
}

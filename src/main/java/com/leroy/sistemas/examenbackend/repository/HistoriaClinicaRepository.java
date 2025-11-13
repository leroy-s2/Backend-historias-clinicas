package com.leroy.sistemas.examenbackend.repository;

import com.leroy.sistemas.examenbackend.entity.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Long> {

    List<HistoriaClinica> findByPaciente_PacDniOrderByHistFechaAtencionDesc(String pacienteDni);

    List<HistoriaClinica> findByMedico_MedCmpOrderByHistFechaAtencionDesc(String medicoCmp);

    @Query("SELECT h FROM HistoriaClinica h WHERE h.histFechaAtencion BETWEEN :fechaInicio AND :fechaFin ORDER BY h.histFechaAtencion DESC")
    List<HistoriaClinica> findByFechaAtencionBetween(@Param("fechaInicio") LocalDateTime fechaInicio,
                                                     @Param("fechaFin") LocalDateTime fechaFin);

    @Query("SELECT h FROM HistoriaClinica h WHERE " +
           "LOWER(h.histDiagnostico) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "LOWER(h.histAnalisis) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "LOWER(h.histTratamiento) LIKE LOWER(CONCAT('%', :filtro, '%'))")
    List<HistoriaClinica> buscarHistoriasClinicas(@Param("filtro") String filtro);

    @Query("SELECT COUNT(h) FROM HistoriaClinica h WHERE h.paciente.pacDni = :pacienteDni")
    Long countByPacienteDni(@Param("pacienteDni") String pacienteDni);
}

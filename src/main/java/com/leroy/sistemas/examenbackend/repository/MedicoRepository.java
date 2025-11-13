package com.leroy.sistemas.examenbackend.repository;

import com.leroy.sistemas.examenbackend.entity.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, String> {

    List<Medico> findByEspeNombreContainingIgnoreCase(String especialidad);

    @Query("SELECT m FROM Medico m WHERE " +
           "LOWER(m.medNombre) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "LOWER(m.medApellidos) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "LOWER(m.espeNombre) LIKE LOWER(CONCAT('%', :filtro, '%')) OR " +
           "m.medCmp LIKE CONCAT('%', :filtro, '%')")
    List<Medico> buscarMedicos(@Param("filtro") String filtro);

    boolean existsByMedCmp(String medCmp);
}

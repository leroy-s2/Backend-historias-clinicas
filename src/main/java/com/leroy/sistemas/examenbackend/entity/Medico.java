package com.leroy.sistemas.examenbackend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "medico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medico {

    @Id
    @Column(name = "med_cmp", length = 10)
    private String medCmp;

    @Column(name = "med_nombre", nullable = false, length = 100)
    private String medNombre;

    @Column(name = "med_apellidos", nullable = false, length = 100)
    private String medApellidos;

    @Column(name = "espe_nombre", nullable = false, length = 100)
    private String espeNombre;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference("medico-historias")
    private List<HistoriaClinica> historiasClinicas;
}

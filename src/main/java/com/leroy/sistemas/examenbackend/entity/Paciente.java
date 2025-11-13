package com.leroy.sistemas.examenbackend.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "paciente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paciente {

    @Id
    @Column(name = "pac_dni", length = 8)
    private String pacDni;

    @Column(name = "pac_nombre", nullable = false, length = 100)
    private String pacNombre;

    @Column(name = "pac_apellido_paterno", nullable = false, length = 100)
    private String pacApellidoPaterno;

    @Column(name = "pac_apellido_materno", nullable = false, length = 100)
    private String pacApellidoMaterno;

    @Column(name = "pac_direccion", length = 255)
    private String pacDireccion;

    @Column(name = "pac_telefono", length = 15)
    private String pacTelefono;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference("paciente-historias")
    private List<HistoriaClinica> historiasClinicas;
}

package com.leroy.sistemas.examenbackend.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "historia_clinica")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hist_id")
    private Long histId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pac_dni", referencedColumnName = "pac_dni")
    @JsonBackReference("paciente-historias")
    @NotNull(message = "El paciente es obligatorio")
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "med_cmp", referencedColumnName = "med_cmp")
    @JsonBackReference("medico-historias")
    @NotNull(message = "El médico es obligatorio")
    private Medico medico;

    @Column(name = "hist_fecha_atencion")
    @NotNull(message = "La fecha de atención es obligatoria")
    private LocalDateTime histFechaAtencion;

    @Column(name = "hist_diagnostico", nullable = false, length = 500)
    @NotBlank(message = "El diagnóstico es obligatorio")
    @Size(min = 10, max = 500, message = "El diagnóstico debe tener entre 10 y 500 caracteres")
    private String histDiagnostico;

    @Column(name = "hist_analisis", length = 1000)
    @Size(max = 1000, message = "El análisis no puede superar los 1000 caracteres")
    private String histAnalisis;

    @Column(name = "hist_tratamiento", length = 1000)
    @Size(max = 1000, message = "El tratamiento no puede superar los 1000 caracteres")
    private String histTratamiento;

    @PrePersist
    public void prePersist() {
        if (histFechaAtencion == null) {
            histFechaAtencion = LocalDateTime.now();
        }
    }
}

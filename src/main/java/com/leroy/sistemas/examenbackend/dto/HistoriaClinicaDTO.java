package com.leroy.sistemas.examenbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoriaClinicaDTO {

    private Long histId;

    @NotBlank(message = "El DNI del paciente es obligatorio")
    private String pacienteDni;

    @NotBlank(message = "El CMP del médico es obligatorio")
    private String medicoCmp;

    private LocalDateTime histFechaAtencion;

    @NotBlank(message = "El diagnóstico es obligatorio")
    @Size(min = 10, max = 500, message = "El diagnóstico debe tener entre 10 y 500 caracteres")
    private String histDiagnostico;

    @Size(max = 1000, message = "El análisis no puede superar los 1000 caracteres")
    private String histAnalisis;

    @Size(max = 1000, message = "El tratamiento no puede superar los 1000 caracteres")
    private String histTratamiento;

    // DTOs adicionales para respuesta con información completa
    private String pacienteNombre;
    private String pacienteApellidos;
    private String medicoNombre;
    private String medicoApellidos;
    private String medicoEspecialidad;
}

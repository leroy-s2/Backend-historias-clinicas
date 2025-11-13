package com.leroy.sistemas.examenbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacienteDTO {

    @Pattern(regexp = "^\\d{8}$", message = "El DNI debe tener 8 dígitos")
    @NotBlank(message = "El DNI es obligatorio")
    private String pacDni;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String pacNombre;

    @NotBlank(message = "El apellido paterno es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido paterno debe tener entre 2 y 100 caracteres")
    private String pacApellidoPaterno;

    @NotBlank(message = "El apellido materno es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido materno debe tener entre 2 y 100 caracteres")
    private String pacApellidoMaterno;

    private String pacDireccion;

    @Pattern(regexp = "^[0-9+\\-\\s]*$", message = "El teléfono solo puede contener números, espacios, + y -")
    private String pacTelefono;
}

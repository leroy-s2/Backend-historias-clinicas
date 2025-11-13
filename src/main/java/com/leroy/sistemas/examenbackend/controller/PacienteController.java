package com.leroy.sistemas.examenbackend.controller;

import com.leroy.sistemas.examenbackend.dto.PacienteDTO;
import com.leroy.sistemas.examenbackend.entity.Paciente;
import com.leroy.sistemas.examenbackend.service.PacienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
@Tag(name = "Pacientes", description = "Gestión de pacientes")
@CrossOrigin(origins = "*")
public class PacienteController {

    private final PacienteService pacienteService;

    @GetMapping
    @Operation(summary = "Listar todos los pacientes", description = "Obtiene la lista completa de pacientes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de pacientes obtenida exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<List<Paciente>> listarTodos() {
        List<Paciente> pacientes = pacienteService.listarTodos();
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/{dni}")
    @Operation(summary = "Buscar paciente por DNI", description = "Obtiene un paciente específico por su DNI")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paciente encontrado"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado"),
            @ApiResponse(responseCode = "400", description = "DNI inválido")
    })
    public ResponseEntity<Paciente> buscarPorDni(
            @Parameter(description = "DNI del paciente", example = "12345678")
            @PathVariable String dni) {
        return pacienteService.buscarPorDni(dni)
                .map(paciente -> ResponseEntity.ok(paciente))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo paciente", description = "Crea un nuevo paciente en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Paciente creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "409", description = "Paciente ya existe con ese DNI")
    })
    public ResponseEntity<Paciente> crear(@Valid @RequestBody PacienteDTO pacienteDTO) {
        try {
            Paciente nuevoPaciente = pacienteService.crear(pacienteDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPaciente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PutMapping("/{dni}")
    @Operation(summary = "Actualizar paciente", description = "Actualiza los datos de un paciente existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paciente actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<Paciente> actualizar(
            @Parameter(description = "DNI del paciente a actualizar")
            @PathVariable String dni,
            @Valid @RequestBody PacienteDTO pacienteDTO) {
        try {
            Paciente pacienteActualizado = pacienteService.actualizar(dni, pacienteDTO);
            return ResponseEntity.ok(pacienteActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{dni}")
    @Operation(summary = "Eliminar paciente", description = "Elimina un paciente del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Paciente eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado"),
            @ApiResponse(responseCode = "409", description = "No se puede eliminar el paciente (tiene historias clínicas)")
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "DNI del paciente a eliminar")
            @PathVariable String dni) {
        try {
            pacienteService.eliminar(dni);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar pacientes", description = "Busca pacientes por nombre, apellidos o DNI")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Parámetro de búsqueda inválido")
    })
    public ResponseEntity<List<Paciente>> buscarPacientes(
            @Parameter(description = "Término de búsqueda (nombre, apellido o DNI)", example = "Juan")
            @RequestParam String filtro) {
        List<Paciente> pacientes = pacienteService.buscarPacientes(filtro);
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/existe/{dni}")
    @Operation(summary = "Verificar existencia de paciente", description = "Verifica si existe un paciente con el DNI especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Verificación realizada exitosamente")
    })
    public ResponseEntity<Boolean> existePaciente(
            @Parameter(description = "DNI del paciente a verificar")
            @PathVariable String dni) {
        boolean existe = pacienteService.existePorDni(dni);
        return ResponseEntity.ok(existe);
    }
}

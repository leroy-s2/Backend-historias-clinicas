package com.leroy.sistemas.examenbackend.controller;

import com.leroy.sistemas.examenbackend.dto.HistoriaClinicaDTO;
import com.leroy.sistemas.examenbackend.service.HistoriaClinicaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/historias-clinicas")
@RequiredArgsConstructor
@Tag(name = "Historias Clínicas", description = "Gestión de historias clínicas")
@CrossOrigin(origins = "*")
public class HistoriaClinicaController {

    private final HistoriaClinicaService historiaClinicaService;

    @GetMapping
    @Operation(summary = "Listar todas las historias clínicas", description = "Obtiene la lista completa de historias clínicas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de historias clínicas obtenida exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<List<HistoriaClinicaDTO>> listarTodas() {
        List<HistoriaClinicaDTO> historias = historiaClinicaService.listarTodas();
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar historia clínica por ID", description = "Obtiene una historia clínica específica por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historia clínica encontrada"),
            @ApiResponse(responseCode = "404", description = "Historia clínica no encontrada"),
            @ApiResponse(responseCode = "400", description = "ID inválido")
    })
    public ResponseEntity<HistoriaClinicaDTO> buscarPorId(
            @Parameter(description = "ID de la historia clínica", example = "1")
            @PathVariable Long id) {
        return historiaClinicaService.buscarPorId(id)
                .map(historia -> ResponseEntity.ok(historia))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nueva historia clínica", description = "Crea una nueva historia clínica en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Historia clínica creada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "404", description = "Paciente o médico no encontrado")
    })
    public ResponseEntity<HistoriaClinicaDTO> crear(@Valid @RequestBody HistoriaClinicaDTO historiaDTO) {
        try {
            HistoriaClinicaDTO nuevaHistoria = historiaClinicaService.crear(historiaDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaHistoria);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar historia clínica", description = "Actualiza los datos de una historia clínica existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historia clínica actualizada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Historia clínica no encontrada"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<HistoriaClinicaDTO> actualizar(
            @Parameter(description = "ID de la historia clínica a actualizar")
            @PathVariable Long id,
            @Valid @RequestBody HistoriaClinicaDTO historiaDTO) {
        try {
            HistoriaClinicaDTO historiaActualizada = historiaClinicaService.actualizar(id, historiaDTO);
            return ResponseEntity.ok(historiaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar historia clínica", description = "Elimina una historia clínica del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Historia clínica eliminada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Historia clínica no encontrada")
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID de la historia clínica a eliminar")
            @PathVariable Long id) {
        try {
            historiaClinicaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/paciente/{dni}")
    @Operation(summary = "Buscar historias clínicas por paciente", description = "Obtiene todas las historias clínicas de un paciente específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historias clínicas obtenidas exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    public ResponseEntity<List<HistoriaClinicaDTO>> buscarPorPaciente(
            @Parameter(description = "DNI del paciente", example = "12345678")
            @PathVariable String dni) {
        List<HistoriaClinicaDTO> historias = historiaClinicaService.buscarPorPaciente(dni);
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/medico/{cmp}")
    @Operation(summary = "Buscar historias clínicas por médico", description = "Obtiene todas las historias clínicas atendidas por un médico específico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historias clínicas obtenidas exitosamente"),
            @ApiResponse(responseCode = "404", description = "Médico no encontrado")
    })
    public ResponseEntity<List<HistoriaClinicaDTO>> buscarPorMedico(
            @Parameter(description = "CMP del médico", example = "CMP12345")
            @PathVariable String cmp) {
        List<HistoriaClinicaDTO> historias = historiaClinicaService.buscarPorMedico(cmp);
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/fechas")
    @Operation(summary = "Buscar historias clínicas por rango de fechas", description = "Obtiene historias clínicas dentro de un rango de fechas")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Historias clínicas obtenidas exitosamente"),
            @ApiResponse(responseCode = "400", description = "Formato de fecha inválido")
    })
    public ResponseEntity<List<HistoriaClinicaDTO>> buscarPorFechas(
            @Parameter(description = "Fecha de inicio (formato: yyyy-MM-dd'T'HH:mm:ss)", example = "2023-01-01T00:00:00")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaInicio,
            @Parameter(description = "Fecha de fin (formato: yyyy-MM-dd'T'HH:mm:ss)", example = "2023-12-31T23:59:59")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaFin) {
        List<HistoriaClinicaDTO> historias = historiaClinicaService.buscarPorFechas(fechaInicio, fechaFin);
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar historias clínicas", description = "Busca historias clínicas por diagnóstico, análisis o tratamiento")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Parámetro de búsqueda inválido")
    })
    public ResponseEntity<List<HistoriaClinicaDTO>> buscarHistoriasClinicas(
            @Parameter(description = "Término de búsqueda (diagnóstico, análisis o tratamiento)", example = "diabetes")
            @RequestParam String filtro) {
        List<HistoriaClinicaDTO> historias = historiaClinicaService.buscarHistoriasClinicas(filtro);
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/contar/paciente/{dni}")
    @Operation(summary = "Contar historias clínicas por paciente", description = "Cuenta el número total de historias clínicas de un paciente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Conteo realizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    public ResponseEntity<Long> contarHistoriasPorPaciente(
            @Parameter(description = "DNI del paciente", example = "12345678")
            @PathVariable String dni) {
        Long cantidad = historiaClinicaService.contarHistoriasPorPaciente(dni);
        return ResponseEntity.ok(cantidad);
    }
}

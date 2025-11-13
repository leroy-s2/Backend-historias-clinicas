package com.leroy.sistemas.examenbackend.controller;

import com.leroy.sistemas.examenbackend.dto.MedicoDTO;
import com.leroy.sistemas.examenbackend.entity.Medico;
import com.leroy.sistemas.examenbackend.service.MedicoService;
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
@RequestMapping("/api/medicos")
@RequiredArgsConstructor
@Tag(name = "Médicos", description = "Gestión de médicos")
@CrossOrigin(origins = "*")
public class MedicoController {

    private final MedicoService medicoService;

    @GetMapping
    @Operation(summary = "Listar todos los médicos", description = "Obtiene la lista completa de médicos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de médicos obtenida exitosamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<List<Medico>> listarTodos() {
        List<Medico> medicos = medicoService.listarTodos();
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/{cmp}")
    @Operation(summary = "Buscar médico por CMP", description = "Obtiene un médico específico por su CMP")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Médico encontrado"),
            @ApiResponse(responseCode = "404", description = "Médico no encontrado"),
            @ApiResponse(responseCode = "400", description = "CMP inválido")
    })
    public ResponseEntity<Medico> buscarPorCmp(
            @Parameter(description = "CMP del médico", example = "CMP12345")
            @PathVariable String cmp) {
        return medicoService.buscarPorCmp(cmp)
                .map(medico -> ResponseEntity.ok(medico))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo médico", description = "Crea un nuevo médico en el sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Médico creado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
            @ApiResponse(responseCode = "409", description = "Médico ya existe con ese CMP")
    })
    public ResponseEntity<Medico> crear(@Valid @RequestBody MedicoDTO medicoDTO) {
        try {
            Medico nuevoMedico = medicoService.crear(medicoDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoMedico);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PutMapping("/{cmp}")
    @Operation(summary = "Actualizar médico", description = "Actualiza los datos de un médico existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Médico actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Médico no encontrado"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    public ResponseEntity<Medico> actualizar(
            @Parameter(description = "CMP del médico a actualizar")
            @PathVariable String cmp,
            @Valid @RequestBody MedicoDTO medicoDTO) {
        try {
            Medico medicoActualizado = medicoService.actualizar(cmp, medicoDTO);
            return ResponseEntity.ok(medicoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{cmp}")
    @Operation(summary = "Eliminar médico", description = "Elimina un médico del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Médico eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Médico no encontrado"),
            @ApiResponse(responseCode = "409", description = "No se puede eliminar el médico (tiene historias clínicas)")
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "CMP del médico a eliminar")
            @PathVariable String cmp) {
        try {
            medicoService.eliminar(cmp);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/especialidad/{especialidad}")
    @Operation(summary = "Buscar médicos por especialidad", description = "Busca médicos por su especialidad")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Especialidad inválida")
    })
    public ResponseEntity<List<Medico>> buscarPorEspecialidad(
            @Parameter(description = "Especialidad médica", example = "Cardiología")
            @PathVariable String especialidad) {
        List<Medico> medicos = medicoService.buscarPorEspecialidad(especialidad);
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar médicos", description = "Busca médicos por nombre, apellidos, especialidad o CMP")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente"),
            @ApiResponse(responseCode = "400", description = "Parámetro de búsqueda inválido")
    })
    public ResponseEntity<List<Medico>> buscarMedicos(
            @Parameter(description = "Término de búsqueda (nombre, apellido, especialidad o CMP)", example = "Carlos")
            @RequestParam String filtro) {
        List<Medico> medicos = medicoService.buscarMedicos(filtro);
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/existe/{cmp}")
    @Operation(summary = "Verificar existencia de médico", description = "Verifica si existe un médico con el CMP especificado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Verificación realizada exitosamente")
    })
    public ResponseEntity<Boolean> existeMedico(
            @Parameter(description = "CMP del médico a verificar")
            @PathVariable String cmp) {
        boolean existe = medicoService.existePorCmp(cmp);
        return ResponseEntity.ok(existe);
    }
}

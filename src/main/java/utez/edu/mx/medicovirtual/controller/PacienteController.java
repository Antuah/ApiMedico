package utez.edu.mx.medicovirtual.controller;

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
import utez.edu.mx.medicovirtual.dto.PacienteRequestDTO;
import utez.edu.mx.medicovirtual.dto.PacienteResponseDTO;
import utez.edu.mx.medicovirtual.service.PacienteService;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Pacientes", description = "API para gestión de pacientes y sus síntomas")
public class PacienteController {

    private final PacienteService pacienteService;

    @Operation(summary = "Registrar un nuevo paciente",
               description = "Crea un nuevo registro de paciente con su información básica y síntomas")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Paciente registrado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    @PostMapping
    public ResponseEntity<PacienteResponseDTO> registrarPaciente(@Valid @RequestBody PacienteRequestDTO request) {
        PacienteResponseDTO paciente = pacienteService.registrarPaciente(request);
        return new ResponseEntity<>(paciente, HttpStatus.CREATED);
    }

    @Operation(summary = "Obtener todos los pacientes",
               description = "Retorna la lista completa de pacientes registrados, ordenados por fecha de registro")
    @ApiResponse(responseCode = "200", description = "Lista de pacientes obtenida exitosamente")
    @GetMapping
    public ResponseEntity<List<PacienteResponseDTO>> obtenerTodosPacientes() {
        List<PacienteResponseDTO> pacientes = pacienteService.obtenerTodosPacientes();
        return ResponseEntity.ok(pacientes);
    }

    @Operation(summary = "Obtener paciente por ID",
               description = "Busca y retorna un paciente específico por su identificador único")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Paciente encontrado"),
        @ApiResponse(responseCode = "404", description = "Paciente no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponseDTO> obtenerPacientePorId(
            @Parameter(description = "ID único del paciente") @PathVariable Long id) {
        return pacienteService.obtenerPacientePorId(id)
                .map(paciente -> ResponseEntity.ok(paciente))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Buscar pacientes",
               description = "Busca pacientes por nombre o por síntomas específicos")
    @ApiResponse(responseCode = "200", description = "Búsqueda realizada exitosamente")
    @GetMapping("/buscar")
    public ResponseEntity<List<PacienteResponseDTO>> buscarPacientes(
            @Parameter(description = "Nombre del paciente a buscar") @RequestParam(required = false) String nombre,
            @Parameter(description = "Síntoma a buscar en los registros") @RequestParam(required = false) String sintoma) {

        List<PacienteResponseDTO> pacientes;

        if (nombre != null && !nombre.isEmpty()) {
            pacientes = pacienteService.buscarPacientesPorNombre(nombre);
        } else if (sintoma != null && !sintoma.isEmpty()) {
            pacientes = pacienteService.buscarPacientesPorSintomas(sintoma);
        } else {
            pacientes = pacienteService.obtenerTodosPacientes();
        }

        return ResponseEntity.ok(pacientes);
    }
}

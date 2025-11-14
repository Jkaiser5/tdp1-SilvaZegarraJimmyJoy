package com.msOperacion.msOperacion.controller;

import com.msOperacion.msOperacion.dto.OperacionDto;
import com.msOperacion.msOperacion.service.OperacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import com.msOperacion.msOperacion.exception.ErrorResponse; // Importar ErrorResponse
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/operaciones") // Centralización de rutas
public class OperacionController {

    private final OperacionService operacionService;

    public OperacionController(OperacionService operacionService) {
        this.operacionService = operacionService;
    }

    // --- Endpoint para Registrar (Tu requisito) ---
    @Operation(summary = "Registrar una nueva operación", 
               description = "Endpoint para crear una nueva operación en el sistema.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Operación registrada exitosamente",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = OperacionDto.class))),
        @ApiResponse(responseCode = "400", description = "Solicitud inválida"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    @PostMapping("/registrar") // Endpoint "Registrar" del examen
    public ResponseEntity<OperacionDto> registrar(@RequestBody OperacionDto operacionDto) {
        OperacionDto operacionCreada = operacionService.registrarOperacion(operacionDto);
        return new ResponseEntity<>(operacionCreada, HttpStatus.CREATED);
    }

    // --- Endpoint para Buscar (Para probar excepciones) ---
    @Operation(summary = "Buscar una operación por ID",
               description = "Obtiene los detalles de una operación específica por su ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Operación encontrada",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = OperacionDto.class))),
        @ApiResponse(responseCode = "404", description = "Operación no encontrada",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                     content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/buscar/{id}")
    public ResponseEntity<OperacionDto> buscarPorId(@PathVariable Long id) {
        OperacionDto operacionEncontrada = operacionService.buscarPorId(id);
        return ResponseEntity.ok(operacionEncontrada);
    }
}
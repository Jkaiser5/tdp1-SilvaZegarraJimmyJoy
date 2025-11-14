package com.Producto.exception;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;
import java.util.HashMap;

@RestControllerAdvice // Actúa como un interceptor global de excepciones
public class GlobalExceptionHandler {

    // Este método se activa solo cuando un controlador lanza EntityNotFoundException
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEntityNotFound(EntityNotFoundException ex) {
        
        // Aquí es donde deberías usar un logger para cumplir con
        // "Implementar un log de errores en un archivo de texto"
        // (Spring ya lo hace si configuraste el logging.file.name)
        // log.error(ex.getMessage());

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Recurso no encontrado");
        errorResponse.put("mensaje", ex.getMessage());
        
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND); // Retorna 404
    }
}
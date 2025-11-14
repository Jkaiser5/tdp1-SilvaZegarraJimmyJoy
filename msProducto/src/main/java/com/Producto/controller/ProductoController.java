package com.Producto.controller;

import com.Producto.dto.PrecioUpdateDto;
import com.Producto.dto.ProductoResponseDto;
import com.Producto.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos") // Ruta centralizada (Punto 4)
@RequiredArgsConstructor
@Tag(name = "Producto API", description = "Gestión de Productos") // Para Swagger
public class ProductoController {

    private final ProductoService productoService;

    // Endpoint: "ActualizarPrecio" (Punto 2)
    @Operation(summary = "Actualiza el precio de un producto por ID")
    @PatchMapping("/{id}/precio")
    public ResponseEntity<ProductoResponseDto> actualizarPrecio(
            @PathVariable Long id,
            @RequestBody PrecioUpdateDto precioUpdateDto) {
        
        ProductoResponseDto productoActualizado = productoService.actualizarPrecio(id, precioUpdateDto);
        return ResponseEntity.ok(productoActualizado); // Retorna 200 OK
    }
}
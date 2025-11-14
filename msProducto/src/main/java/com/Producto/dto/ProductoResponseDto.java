package com.Producto.dto;

import lombok.Data;

@Data
public class ProductoResponseDto {
    // Los campos que queremos mostrar
    private Long idProducto;
    private String nombre;
    private Double precio;
}
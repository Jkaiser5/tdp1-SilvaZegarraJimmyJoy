package com.Producto.mapper;

import com.Producto.dto.ProductoResponseDto;
import com.Producto.entity.Producto;
import org.springframework.stereotype.Component;

@Component // Lo marcamos como un componente para poder inyectarlo
public class ProductoMapper {

    // Convierte de Entidad a DTO de Respuesta
    public ProductoResponseDto toResponseDto(Producto producto) {
        ProductoResponseDto dto = new ProductoResponseDto();
        dto.setIdProducto(producto.getIdProducto());
        dto.setNombre(producto.getNombre());
        dto.setPrecio(producto.getPrecio());
        return dto;
    }
}
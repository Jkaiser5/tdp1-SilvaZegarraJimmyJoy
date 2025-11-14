package com.Producto.service;

import com.Producto.dto.PrecioUpdateDto;
import com.Producto.dto.ProductoResponseDto;

public interface ProductoService {
    ProductoResponseDto actualizarPrecio(Long id, PrecioUpdateDto precioUpdateDto);
}
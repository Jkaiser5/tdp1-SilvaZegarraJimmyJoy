package com.Producto.service.impl;

import com.Producto.dto.PrecioUpdateDto;
import com.Producto.dto.ProductoResponseDto;
import com.Producto.entity.Producto;
import com.Producto.mapper.ProductoMapper;
import com.Producto.repository.ProductoRepository;
import com.Producto.service.ProductoService;
import jakarta.persistence.EntityNotFoundException; // ¡Importante!
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor // Inyecta las dependencias (final) por constructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    @Override
    public ProductoResponseDto actualizarPrecio(Long id, PrecioUpdateDto precioUpdateDto) {
        // 1. Buscamos el producto en la BD
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado con id: " + id));

        // 2. Actualizamos el campo
        producto.setPrecio(precioUpdateDto.getPrecio());

        // 3. Guardamos los cambios en la BD
        Producto productoActualizado = productoRepository.save(producto);

        // 4. Usamos el Mapper para convertir la entidad a DTO y lo retornamos
        return productoMapper.toResponseDto(productoActualizado);
    }
}
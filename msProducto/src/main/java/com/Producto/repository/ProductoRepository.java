package com.Producto.repository;

import com.Producto.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // JpaRepository ya nos da todos los métodos básicos.
    // No necesitamos añadir nada más por ahora.
}
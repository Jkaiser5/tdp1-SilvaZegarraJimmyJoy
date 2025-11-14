package com.Producto.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "producto") // El nombre de la tabla como pide el examen
@Data // Genera getters, setters, toString, etc.
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProducto; // idProducto

    @Column(nullable = false)
    private String nombre; // nombre

    @Column(nullable = false)
    private Double precio; // precio
}
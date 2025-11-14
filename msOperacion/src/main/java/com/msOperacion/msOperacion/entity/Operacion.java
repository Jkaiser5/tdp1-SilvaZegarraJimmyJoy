package com.msOperacion.msOperacion.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "operacion")
public class Operacion {
    @Id
    @Column (name = "idOperacion")
    private long idOperacion;

    @Column(name = "idCliente")
    private long idCliente;

    @Column (name = "tipoOperacion")
    private String  tipoOperacion;

    @Column (name = "total")
    private double total;
    
}

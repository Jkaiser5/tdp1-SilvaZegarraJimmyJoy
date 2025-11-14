package com.msOperacion.msOperacion.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OperacionDto {

    private long idOperacion;
    private long idCliente;
    private String tipoOperacion;
    private double total;
    
}
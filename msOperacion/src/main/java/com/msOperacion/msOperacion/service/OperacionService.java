package com.msOperacion.msOperacion.service;

import com.msOperacion.msOperacion.dto.OperacionDto;

public interface OperacionService {

    OperacionDto registrarOperacion(OperacionDto operacionDto);
    OperacionDto buscarPorId(Long id);
    
}

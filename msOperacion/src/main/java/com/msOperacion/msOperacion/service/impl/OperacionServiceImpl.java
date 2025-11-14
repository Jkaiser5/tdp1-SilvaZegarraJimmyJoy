package com.msOperacion.msOperacion.service.impl;

import com.msOperacion.msOperacion.dto.OperacionDto;
import com.msOperacion.msOperacion.entity.Operacion;
// ... existing code ...
import com.msOperacion.msOperacion.exception.ResourceNotFoundException; // <-- IMPORTAR
import com.msOperacion.msOperacion.mapper.OperacionMapper;
import com.msOperacion.msOperacion.repository.OperacionRepository;
import com.msOperacion.msOperacion.service.OperacionService;

// ... existing code ...
import org.springframework.stereotype.Service;
@Service 
public class OperacionServiceImpl implements OperacionService {

 private final OperacionRepository operacionRepository;
    private final OperacionMapper operacionMapper;

    // Spring inyectará automáticamente el Repository y el Mapper que creamos.
    public OperacionServiceImpl(OperacionRepository operacionRepository, 
                                  OperacionMapper operacionMapper) {
        // CORRECCIÓN: El constructor debe asignar las dependencias
        this.operacionRepository = operacionRepository;
        this.operacionMapper = operacionMapper;
    }
    @Override
    public OperacionDto registrarOperacion(OperacionDto operacionDto) {
        Operacion operacionEntidad = operacionMapper.toEntity(operacionDto);
        Operacion operacionGuardada = operacionRepository.save(operacionEntidad);
        return operacionMapper.toDto(operacionGuardada);
    }

    @Override
    public OperacionDto buscarPorId(Long id) {
        Operacion operacion = operacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Operación no encontrada con el ID: " + id));        
        return operacionMapper.toDto(operacion);
    }
}
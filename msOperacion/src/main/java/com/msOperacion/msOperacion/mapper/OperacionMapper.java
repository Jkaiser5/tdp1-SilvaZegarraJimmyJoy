package com.msOperacion.msOperacion.mapper;

import com.msOperacion.msOperacion.dto.OperacionDto;
import com.msOperacion.msOperacion.entity.Operacion;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring") 
public interface OperacionMapper {

    // Instancia para poder llamarlo
    OperacionMapper INSTANCE = Mappers.getMapper(OperacionMapper.class);

    OperacionDto toDto(Operacion operacion);

    Operacion toEntity(OperacionDto operacionDto);

    List<OperacionDto> toDtoList(List<Operacion> listaOperaciones);
    
}
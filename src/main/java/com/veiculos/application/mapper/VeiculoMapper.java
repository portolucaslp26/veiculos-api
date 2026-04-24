package com.veiculos.application.mapper;

import com.veiculos.domain.model.Veiculo;
import com.veiculos.web.dto.VeiculoRequestDTO;
import com.veiculos.web.dto.VeiculoResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface VeiculoMapper {

    Veiculo toEntity(VeiculoRequestDTO dto);

    VeiculoResponseDTO toResponseDTO(Veiculo entity);
}
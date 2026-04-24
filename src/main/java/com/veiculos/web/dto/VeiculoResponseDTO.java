package com.veiculos.web.dto;

import com.veiculos.domain.model.Marca;
import java.math.BigDecimal;

public record VeiculoResponseDTO(
    Long id,
    String descricao,
    Marca marca,
    String modelo,
    String opcionais,
    BigDecimal valor
) {}
package com.veiculos.web.dto;

import com.veiculos.domain.model.Marca;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record VeiculoRequestDTO(
    @NotBlank(message = "Descrição é obrigatória")
    String descricao,
    
    @NotNull(message = "Marca é obrigatória")
    Marca marca,
    
    @NotBlank(message = "Modelo é obrigatório")
    String modelo,
    
    String opcionais,
    
    @NotNull(message = "Valor é obrigatório")
    @Positive(message = "Valor deve ser positivo")
    java.math.BigDecimal valor
) {}
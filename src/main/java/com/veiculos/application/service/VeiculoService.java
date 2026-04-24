package com.veiculos.application.service;

import com.veiculos.web.dto.VeiculoRequestDTO;
import com.veiculos.web.dto.VeiculoResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VeiculoService {

    VeiculoResponseDTO criar(VeiculoRequestDTO dto);

    VeiculoResponseDTO atualizar(Long id, VeiculoRequestDTO dto);

    Page<VeiculoResponseDTO> listar(Pageable pageable);

    VeiculoResponseDTO buscarPorId(Long id);

    void excluir(Long id);
}
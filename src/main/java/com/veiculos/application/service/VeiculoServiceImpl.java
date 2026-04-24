package com.veiculos.application.service;

import com.veiculos.application.mapper.VeiculoMapper;
import com.veiculos.domain.model.Veiculo;
import com.veiculos.domain.repository.VeiculoRepository;
import com.veiculos.web.dto.VeiculoRequestDTO;
import com.veiculos.web.dto.VeiculoResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class VeiculoServiceImpl implements VeiculoService {

    private final VeiculoRepository veiculoRepository;
    private final VeiculoMapper veiculoMapper;

    public VeiculoServiceImpl(VeiculoRepository veiculoRepository, VeiculoMapper veiculoMapper) {
        this.veiculoRepository = veiculoRepository;
        this.veiculoMapper = veiculoMapper;
    }

    @Override
    public VeiculoResponseDTO criar(VeiculoRequestDTO dto) {
        Veiculo veiculo = veiculoMapper.toEntity(dto);
        Veiculo salvo = veiculoRepository.save(veiculo);
        return veiculoMapper.toResponseDTO(salvo);
    }

    @Override
    public VeiculoResponseDTO atualizar(Long id, VeiculoRequestDTO dto) {
        Veiculo veiculo = veiculoRepository.findById(id)
            .orElseThrow(() -> new VeiculoNotFoundException(id));
        
        veiculo.setDescricao(dto.descricao());
        veiculo.setMarca(dto.marca());
        veiculo.setModelo(dto.modelo());
        veiculo.setOpcionais(dto.opcionais());
        veiculo.setValor(dto.valor());
        
        Veiculo atualizado = veiculoRepository.save(veiculo);
        return veiculoMapper.toResponseDTO(atualizado);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VeiculoResponseDTO> listar(Pageable pageable) {
        Page<Veiculo> page = veiculoRepository.findAll(pageable);
        return page.map(veiculoMapper::toResponseDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public VeiculoResponseDTO buscarPorId(Long id) {
        Veiculo veiculo = veiculoRepository.findById(id)
            .orElseThrow(() -> new VeiculoNotFoundException(id));
        return veiculoMapper.toResponseDTO(veiculo);
    }

    @Override
    public void excluir(Long id) {
        if (!veiculoRepository.existsById(id)) {
            throw new VeiculoNotFoundException(id);
        }
        veiculoRepository.deleteById(id);
    }
}
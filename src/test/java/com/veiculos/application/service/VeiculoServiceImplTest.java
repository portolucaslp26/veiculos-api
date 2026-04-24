package com.veiculos.application.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.veiculos.application.mapper.VeiculoMapper;
import com.veiculos.domain.model.Marca;
import com.veiculos.domain.model.Veiculo;
import com.veiculos.domain.repository.VeiculoRepository;
import com.veiculos.web.dto.VeiculoRequestDTO;
import com.veiculos.web.dto.VeiculoResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes Unitários - VeiculoServiceImpl")
class VeiculoServiceImplTest {

    @Mock
    private VeiculoRepository veiculoRepository;

    @Mock
    private VeiculoMapper veiculoMapper;

    @InjectMocks
    private VeiculoServiceImpl veiculoService;

    private Veiculo veiculo;
    private VeiculoRequestDTO requestDTO;
    private VeiculoResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        veiculo = new Veiculo("Carro novo", Marca.TOYOTA, "Corolla", "Ar condicionado", new BigDecimal("120000"));
        veiculo.setId(1L);

        requestDTO = new VeiculoRequestDTO("Carro novo", Marca.TOYOTA, "Corolla", "Ar condicionado", new BigDecimal("120000"));

        responseDTO = new VeiculoResponseDTO(1L, "Carro novo", Marca.TOYOTA, "Corolla", "Ar condicionado", new BigDecimal("120000"));
    }

    @Nested
    @DisplayName("Criar Veículo")
    class CriarVeiculo {

        @Test
        @DisplayName("Deve criar veículo com sucesso")
        void deveCriarVeiculoComSucesso() {
            when(veiculoMapper.toEntity(requestDTO)).thenReturn(veiculo);
            when(veiculoRepository.save(any(Veiculo.class))).thenReturn(veiculo);
            when(veiculoMapper.toResponseDTO(veiculo)).thenReturn(responseDTO);

            VeiculoResponseDTO result = veiculoService.criar(requestDTO);

            assertNotNull(result);
            assertEquals(1L, result.id());
            assertEquals("Carro novo", result.descricao());
            assertEquals(Marca.TOYOTA, result.marca());
            verify(veiculoRepository, times(1)).save(any(Veiculo.class));
        }

        @Test
        @DisplayName("Deve salvar veículo com todos os campos")
        void deveSalvarVeiculoComTodosOsCampos() {
            when(veiculoMapper.toEntity(requestDTO)).thenReturn(veiculo);
            when(veiculoRepository.save(any(Veiculo.class))).thenAnswer(invocation -> {
                Veiculo v = invocation.getArgument(0);
                v.setId(1L);
                return v;
            });
            when(veiculoMapper.toResponseDTO(any(Veiculo.class))).thenReturn(responseDTO);

            veiculoService.criar(requestDTO);

            verify(veiculoMapper).toEntity(requestDTO);
            verify(veiculoRepository).save(any(Veiculo.class));
        }
    }

    @Nested
    @DisplayName("Atualizar Veículo")
    class AtualizarVeiculo {

        @Test
        @DisplayName("Deve atualizar veículo com sucesso")
        void deveAtualizarVeiculoComSucesso() {
            VeiculoRequestDTO updateDTO = new VeiculoRequestDTO("Carro usado", Marca.HONDA, "Civic", "Vidros elétricos", new BigDecimal("80000"));

            when(veiculoRepository.findById(1L)).thenReturn(Optional.of(veiculo));
            when(veiculoRepository.save(any(Veiculo.class))).thenReturn(veiculo);
            when(veiculoMapper.toResponseDTO(any(Veiculo.class))).thenReturn(responseDTO);

            VeiculoResponseDTO result = veiculoService.atualizar(1L, updateDTO);

            assertNotNull(result);
            verify(veiculoRepository).findById(1L);
            verify(veiculoRepository).save(any(Veiculo.class));
        }

        @Test
        @DisplayName("Deve lançar VeiculoNotFoundException quando veículo não existe")
        void deveLancarExcecaoQuandoVeiculoNaoExiste() {
            when(veiculoRepository.findById(999L)).thenReturn(Optional.empty());

            assertThrows(VeiculoNotFoundException.class, () -> veiculoService.atualizar(999L, requestDTO));
        }

        @Test
        @DisplayName("Deve atualizar todos os campos do veículo")
        void deveAtualizarTodosOsCampos() {
            VeiculoRequestDTO updateDTO = new VeiculoRequestDTO("Novo modelo", Marca.BMW, "X5", "Completo", new BigDecimal("500000"));
            Veiculo veiculoAtualizado = new Veiculo("Novo modelo", Marca.BMW, "X5", "Completo", new BigDecimal("500000"));
            veiculoAtualizado.setId(1L);

            when(veiculoRepository.findById(1L)).thenReturn(Optional.of(veiculo));
            when(veiculoRepository.save(any(Veiculo.class))).thenReturn(veiculoAtualizado);
            when(veiculoMapper.toResponseDTO(any(Veiculo.class))).thenReturn(new VeiculoResponseDTO(1L, "Novo modelo", Marca.BMW, "X5", "Completo", new BigDecimal("500000")));

            veiculoService.atualizar(1L, updateDTO);

            verify(veiculoRepository).save(argThat(v -> 
                v.getDescricao().equals("Novo modelo") &&
                v.getMarca() == Marca.BMW &&
                v.getModelo().equals("X5")
            ));
        }
    }

    @Nested
    @DisplayName("Listar Veículos")
    class ListarVeiculos {

        @Test
        @DisplayName("Deve listar veículos com paginação")
        void deveListarVeiculosComPaginacao() {
            Pageable pageable = PageRequest.of(0, 10);
            List<Veiculo> veiculos = Arrays.asList(veiculo);
            Page<Veiculo> page = new PageImpl<>(veiculos, pageable, 1);

            when(veiculoRepository.findAll(pageable)).thenReturn(page);
            when(veiculoMapper.toResponseDTO(any(Veiculo.class))).thenReturn(responseDTO);

            Page<VeiculoResponseDTO> result = veiculoService.listar(pageable);

            assertNotNull(result);
            assertEquals(1, result.getTotalElements());
            assertEquals(1, result.getContent().size());
            verify(veiculoRepository).findAll(pageable);
        }

        @Test
        @DisplayName("Deve retornar página vazia quando não existirem veículos")
        void deveRetornarPaginaVazia() {
            Pageable pageable = PageRequest.of(0, 10);
            Page<Veiculo> emptyPage = new PageImpl<>(List.of(), pageable, 0);

            when(veiculoRepository.findAll(pageable)).thenReturn(emptyPage);

            Page<VeiculoResponseDTO> result = veiculoService.listar(pageable);

            assertNotNull(result);
            assertEquals(0, result.getTotalElements());
            assertTrue(result.getContent().isEmpty());
        }

        @Test
        @DisplayName("Deve mapear todos os veículos para DTO")
        void deveMapearTodosOsVeiculosParaDTO() {
            Pageable pageable = PageRequest.of(0, 10);
            Veiculo veiculo2 = new Veiculo("Outro carro", Marca.FORD, "Ka", "Básico", new BigDecimal("50000"));
            veiculo2.setId(2L);
            
            List<Veiculo> veiculos = Arrays.asList(veiculo, veiculo2);
            Page<Veiculo> page = new PageImpl<>(veiculos, pageable, 2);

            VeiculoResponseDTO response2 = new VeiculoResponseDTO(2L, "Outro carro", Marca.FORD, "Ka", "Básico", new BigDecimal("50000"));

            when(veiculoRepository.findAll(pageable)).thenReturn(page)
            .thenReturn(page);
            when(veiculoMapper.toResponseDTO(veiculo)).thenReturn(responseDTO);
            when(veiculoMapper.toResponseDTO(veiculo2)).thenReturn(response2);

            Page<VeiculoResponseDTO> result = veiculoService.listar(pageable);

            assertEquals(2, result.getContent().size());
            verify(veiculoMapper, times(2)).toResponseDTO(any(Veiculo.class));
        }
    }

    @Nested
    @DisplayName("Buscar Por ID")
    class BuscarPorId {

        @Test
        @DisplayName("Deve buscar veículo por ID com sucesso")
        void deveBuscarVeiculoPorIdComSucesso() {
            when(veiculoRepository.findById(1L)).thenReturn(Optional.of(veiculo));
            when(veiculoMapper.toResponseDTO(veiculo)).thenReturn(responseDTO);

            VeiculoResponseDTO result = veiculoService.buscarPorId(1L);

            assertNotNull(result);
            assertEquals(1L, result.id());
            assertEquals("Carro novo", result.descricao());
            verify(veiculoRepository).findById(1L);
        }

        @Test
        @DisplayName("Deve lançar VeiculoNotFoundException quando ID não existe")
        void deveLancarExcecaoQuandoIdNaoExiste() {
            when(veiculoRepository.findById(999L)).thenReturn(Optional.empty());

            assertThrows(VeiculoNotFoundException.class, () -> veiculoService.buscarPorId(999L));
        }

        @Test
        @DisplayName("Deve retornar null quando repository retorna Optional.empty()")
        void deveRetornarExcecaoQuandoOptionalVazio() {
            when(veiculoRepository.findById(1L)).thenReturn(Optional.empty());

            assertThrows(VeiculoNotFoundException.class, () -> veiculoService.buscarPorId(1L));
        }
    }

    @Nested
    @DisplayName("Excluir Veículo")
    class ExcluirVeiculo {

        @Test
        @DisplayName("Deve excluir veículo com sucesso")
        void deveExcluirVeiculoComSucesso() {
            when(veiculoRepository.existsById(1L)).thenReturn(true);
            doNothing().when(veiculoRepository).deleteById(1L);

            veiculoService.excluir(1L);

            verify(veiculoRepository).existsById(1L);
            verify(veiculoRepository).deleteById(1L);
        }

        @Test
        @DisplayName("Deve lançar VeiculoNotFoundException quando veículo não existe")
        void deveLancarExcecaoQuandoVeiculoNaoExiste() {
            when(veiculoRepository.existsById(999L)).thenReturn(false);

            assertThrows(VeiculoNotFoundException.class, () -> veiculoService.excluir(999L));
            verify(veiculoRepository, never()).deleteById(any());
        }

        @Test
        @DisplayName("Não deve chamar deleteById quando veículo não existe")
        void naoDeveChamarDeleteQuandoNaoExiste() {
            when(veiculoRepository.existsById(1L)).thenReturn(false);

            assertThrows(VeiculoNotFoundException.class, () -> veiculoService.excluir(1L));
            verify(veiculoRepository, never()).deleteById(1L);
        }
    }
}
package com.veiculos.web.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.veiculos.application.service.VeiculoService;
import com.veiculos.domain.model.Marca;
import com.veiculos.web.dto.PageResponseDTO;
import com.veiculos.web.dto.VeiculoRequestDTO;
import com.veiculos.web.dto.VeiculoResponseDTO;

@WebMvcTest(VeiculoController.class)
@DisplayName("Testes Unitários - VeiculoController")
class VeiculoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private VeiculoService veiculoService;

    private VeiculoRequestDTO requestDTO;
    private VeiculoResponseDTO responseDTO;
    private String requestJson;

    @BeforeEach
    void setUp() throws Exception {
        requestDTO = new VeiculoRequestDTO("Carro novo", Marca.TOYOTA, "Corolla", "Ar condicionado", new BigDecimal("120000"));
        requestJson = objectMapper.writeValueAsString(requestDTO);

        responseDTO = new VeiculoResponseDTO(1L, "Carro novo", Marca.TOYOTA, "Corolla", "Ar condicionado", new BigDecimal("120000"));
    }

    @Nested
    @DisplayName("POST /api/veiculos")
    class CriarVeiculo {

        @Test
        @DisplayName("Deve criar veículo com sucesso - HTTP 201")
        void deveCriarVeiculoComSucesso() throws Exception {
            when(veiculoService.criar(any(VeiculoRequestDTO.class))).thenReturn(responseDTO);

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestJson))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.id").value(1))
                    .andExpect(jsonPath("$.descricao").value("Carro novo"))
                    .andExpect(jsonPath("$.marca").value("TOYOTA"))
                    .andExpect(jsonPath("$.modelo").value("Corolla"));
        }

        @Test
        @DisplayName("Deve retornar 400 quando descrição está vazia")
        void deveRetornar400QuandoDescricaoVazia() throws Exception {
            String jsonInvalido = "{\"descricao\":\"\",\"marca\":\"TOYOTA\",\"modelo\":\"Corolla\",\"valor\":120000}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 400 quando descrição é nula")
        void deveRetornar400QuandoDescricaoNula() throws Exception {
            String jsonInvalido = "{\"marca\":\"TOYOTA\",\"modelo\":\"Corolla\",\"valor\":120000}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 400 quando marca é nula")
        void deveRetornar400QuandoMarcaNula() throws Exception {
            String jsonInvalido = "{\"descricao\":\"Carro\",\"modelo\":\"Corolla\",\"valor\":120000}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 400 quando modelo está vazio")
        void deveRetornar400QuandoModeloVazio() throws Exception {
            String jsonInvalido = "{\"descricao\":\"Carro\",\"marca\":\"TOYOTA\",\"modelo\":\"\",\"valor\":120000}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 400 quando valor é negativo")
        void deveRetornar400QuandoValorNegativo() throws Exception {
            String jsonInvalido = "{\"descricao\":\"Carro\",\"marca\":\"TOYOTA\",\"modelo\":\"Corolla\",\"valor\":-1000}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 400 quando valor é zero")
        void deveRetornar400QuandoValorZero() throws Exception {
            String jsonInvalido = "{\"descricao\":\"Carro\",\"marca\":\"TOYOTA\",\"modelo\":\"Corolla\",\"valor\":0}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 400 quando valor é nulo")
        void deveRetornar400QuandoValorNulo() throws Exception {
            String jsonInvalido = "{\"descricao\":\"Carro\",\"marca\":\"TOYOTA\",\"modelo\":\"Corolla\"}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 400 quando JSON está mal formatado")
        void deveRetornar400QuandoJsonMalFormatado() throws Exception {
            String jsonInvalido = "{invalid json}";

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve criar veículo com opcionais nulos")
        void deveCriarVeiculoComOpcionaisNulos() throws Exception {
            String jsonSemOpcionais = "{\"descricao\":\"Carro\",\"marca\":\"TOYOTA\",\"modelo\":\"Corolla\",\"valor\":120000}";
            VeiculoResponseDTO responseSemOpcionais = new VeiculoResponseDTO(1L, "Carro", Marca.TOYOTA, "Corolla", null, new BigDecimal("120000"));
            
            when(veiculoService.criar(any(VeiculoRequestDTO.class))).thenReturn(responseSemOpcionais);

            mockMvc.perform(post("/api/veiculos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonSemOpcionais))
                    .andExpect(status().isCreated());
        }
    }

    @Nested
    @DisplayName("PUT /api/veiculos/{id}")
    class AtualizarVeiculo {

        @Test
        @DisplayName("Deve atualizar veículo com sucesso - HTTP 200")
        void deveAtualizarVeiculoComSucesso() throws Exception {
            when(veiculoService.atualizar(eq(1L), any(VeiculoRequestDTO.class))).thenReturn(responseDTO);

            mockMvc.perform(put("/api/veiculos/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestJson))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1))
                    .andExpect(jsonPath("$.descricao").value("Carro novo"));
        }

        @Test
        @DisplayName("Deve retornar 404 quando veículo não existe")
        void deveRetornar404QuandoVeiculoNaoExiste() throws Exception {
            when(veiculoService.atualizar(eq(999L), any(VeiculoRequestDTO.class)))
                    .thenThrow(new com.veiculos.application.service.VeiculoNotFoundException(999L));

            mockMvc.perform(put("/api/veiculos/999")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestJson))
                    .andExpect(status().isNotFound());
        }

        @Test
        @DisplayName("Deve retornar 400 quando dados inválidos na atualização")
        void deveRetornar400QuandoDadosInvalidos() throws Exception {
            String jsonInvalido = "{\"descricao\":\"\",\"marca\":\"INVALIDA\",\"modelo\":\"\",\"valor\":-100}";

            mockMvc.perform(put("/api/veiculos/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonInvalido))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("GET /api/veiculos")
    class ListarVeiculos {

        @Test
        @DisplayName("Deve listar veículos com paginação - HTTP 200")
        void deveListarVeiculosComPaginacao() throws Exception {
            PageResponseDTO<VeiculoResponseDTO> pageResponse = new PageResponseDTO<>(
                Arrays.asList(responseDTO),
                0,
                10,
                1,
                1,
                true,
                true
            );

            when(veiculoService.listar(any(org.springframework.data.domain.Pageable.class)))
                    .thenReturn(org.springframework.data.domain.Page.empty());

            mockMvc.perform(get("/api/veiculos")
                    .param("page", "0")
                    .param("size", "10"))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Deve listar veículos sem parâmetros de paginação")
        void deveListarVeiculosSemParametros() throws Exception {
            when(veiculoService.listar(any(org.springframework.data.domain.Pageable.class)))
                    .thenReturn(org.springframework.data.domain.Page.empty());

            mockMvc.perform(get("/api/veiculos"))
                    .andExpect(status().isOk());
        }

        @Test
        @DisplayName("Deve aceitar parâmetros de ordenação")
        void deveAceitarParametrosDeOrdenacao() throws Exception {
            when(veiculoService.listar(any(org.springframework.data.domain.Pageable.class)))
                    .thenReturn(org.springframework.data.domain.Page.empty());

            mockMvc.perform(get("/api/veiculos")
                    .param("page", "0")
                    .param("size", "20")
                    .param("sort", "descricao,asc"))
                    .andExpect(status().isOk());
        }
    }

    @Nested
    @DisplayName("GET /api/veiculos/{id}")
    class BuscarPorId {

        @Test
        @DisplayName("Deve buscar veículo por ID com sucesso - HTTP 200")
        void deveBuscarVeiculoPorIdComSucesso() throws Exception {
            when(veiculoService.buscarPorId(1L)).thenReturn(responseDTO);

            mockMvc.perform(get("/api/veiculos/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1))
                    .andExpect(jsonPath("$.descricao").value("Carro novo"))
                    .andExpect(jsonPath("$.marca").value("TOYOTA"));
        }

        @Test
        @DisplayName("Deve retornar 404 quando ID não existe")
        void deveRetornar404QuandoIdNaoExiste() throws Exception {
            when(veiculoService.buscarPorId(999L))
                    .thenThrow(new com.veiculos.application.service.VeiculoNotFoundException(999L));

            mockMvc.perform(get("/api/veiculos/999"))
                    .andExpect(status().isNotFound());
        }

        @Test
        @DisplayName("Deve buscar veículo com ID zero")
        void deveBuscarVeiculoComIdZero() throws Exception {
            when(veiculoService.buscarPorId(0L))
                    .thenThrow(new com.veiculos.application.service.VeiculoNotFoundException(0L));

            mockMvc.perform(get("/api/veiculos/0"))
                    .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("DELETE /api/veiculos/{id}")
    class ExcluirVeiculo {

        @Test
        @DisplayName("Deve excluir veículo com sucesso - HTTP 204")
        void deveExcluirVeiculoComSucesso() throws Exception {
            mockMvc.perform(delete("/api/veiculos/1"))
                    .andExpect(status().isNoContent());
        }

        @Test
        @DisplayName("Deve retornar 404 quando veículo para exclusão não existe")
        void deveRetornar404QuandoVeiculoNaoExiste() throws Exception {
            doThrow(new com.veiculos.application.service.VeiculoNotFoundException(999L))
                    .when(veiculoService).excluir(999L);

            mockMvc.perform(delete("/api/veiculos/999"))
                    .andExpect(status().isNotFound());
        }
    }
}
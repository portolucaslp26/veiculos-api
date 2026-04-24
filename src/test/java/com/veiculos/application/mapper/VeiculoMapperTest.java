package com.veiculos.application.mapper;

import static org.junit.jupiter.api.Assertions.*;

import com.veiculos.domain.model.Marca;
import com.veiculos.domain.model.Veiculo;
import com.veiculos.web.dto.VeiculoRequestDTO;
import com.veiculos.web.dto.VeiculoResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

@DisplayName("Testes Unitários - VeiculoMapper")
class VeiculoMapperTest {

    private VeiculoMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new VeiculoMapperImpl();
    }

    @Nested
    @DisplayName("toEntity - Conversão RequestDTO para Entity")
    class ToEntity {

        @Test
        @DisplayName("Deve converter RequestDTO para Veiculo")
        void deveConverterRequestDTOParaVeiculo() {
            VeiculoRequestDTO dto = new VeiculoRequestDTO(
                "Carro novo",
                Marca.TOYOTA,
                "Corolla",
                "Ar condicionado, Vidro elétrico",
                new BigDecimal("120000")
            );

            Veiculo entity = mapper.toEntity(dto);

            assertNotNull(entity);
            assertEquals("Carro novo", entity.getDescricao());
            assertEquals(Marca.TOYOTA, entity.getMarca());
            assertEquals("Corolla", entity.getModelo());
            assertEquals("Ar condicionado, Vidro elétrico", entity.getOpcionais());
            assertEquals(new BigDecimal("120000"), entity.getValor());
        }

        @Test
        @DisplayName("Deve converter RequestDTO com opcionais nulos")
        void deveConverterRequestDTOComOpcionaisNulos() {
            VeiculoRequestDTO dto = new VeiculoRequestDTO(
                "Carro básico",
                Marca.FORD,
                "Ka",
                null,
                new BigDecimal("50000")
            );

            Veiculo entity = mapper.toEntity(dto);

            assertNotNull(entity);
            assertNull(entity.getOpcionais());
            assertEquals(Marca.FORD, entity.getMarca());
        }

        @Test
        @DisplayName("Deve converter RequestDTO com todos os campos")
        void deveConverterRequestDTOComTodosOsCampos() {
            VeiculoRequestDTO dto = new VeiculoRequestDTO(
                "SUV Luxo",
               Marca.BMW,
                "X5",
                "Teto solar, Rodas 21, Pelle",
                new BigDecimal("500000")
            );

            Veiculo entity = mapper.toEntity(dto);

            assertNotNull(entity);
            assertEquals("SUV Luxo", entity.getDescricao());
            assertEquals(Marca.BMW, entity.getMarca());
            assertEquals("X5", entity.getModelo());
            assertEquals("Teto solar, Rodas 21, Pelle", entity.getOpcionais());
            assertEquals(new BigDecimal("500000"), entity.getValor());
        }

        @Test
        @DisplayName("Deve retornar null quando DTO é null")
        void deveRetornarNullQuandoDTOEhNull() {
            Veiculo entity = mapper.toEntity(null);
            assertNull(entity);
        }
    }

    @Nested
    @DisplayName("toResponseDTO - Conversão Entity para ResponseDTO")
    class ToResponseDTO {

        @Test
        @DisplayName("Deve converter Veiculo para ResponseDTO")
        void deveConverterVeiculoParaResponseDTO() {
            Veiculo entity = new Veiculo("Carro novo", Marca.TOYOTA, "Corolla", "Ar condicionado", new BigDecimal("120000"));
            entity.setId(1L);

            VeiculoResponseDTO dto = mapper.toResponseDTO(entity);

            assertNotNull(dto);
            assertEquals(1L, dto.id());
            assertEquals("Carro novo", dto.descricao());
            assertEquals(Marca.TOYOTA, dto.marca());
            assertEquals("Corolla", dto.modelo());
            assertEquals("Ar condicionado", dto.opcionais());
            assertEquals(new BigDecimal("120000"), dto.valor());
        }

        @Test
        @DisplayName("Deve converter Veiculo com opcionais nulos")
        void deveConverterVeiculoComOpcionaisNulos() {
            Veiculo entity = new Veiculo("Carro básico", Marca.HONDA, "Civic", null, new BigDecimal("80000"));
            entity.setId(2L);

            VeiculoResponseDTO dto = mapper.toResponseDTO(entity);

            assertNotNull(dto);
            assertEquals(2L, dto.id());
            assertNull(dto.opcionais());
        }

        @Test
        @DisplayName("Deve converter Veiculo com ID nulo")
        void deveConverterVeiculoComIdNulo() {
            Veiculo entity = new Veiculo("Carro", Marca.VOLKSWAGEN, "Gol", "Básico", new BigDecimal("40000"));

            VeiculoResponseDTO dto = mapper.toResponseDTO(entity);

            assertNotNull(dto);
            assertNull(dto.id());
        }

        @Test
        @DisplayName("Deve retornar null quando Entity é null")
        void deveRetornarNullQuandoEntityEhNull() {
            VeiculoResponseDTO dto = mapper.toResponseDTO(null);
            assertNull(dto);
        }

        @Test
        @DisplayName("Deve converter todos os campos corretamente")
        void deveConverterTodosOsCamposCorretamente() {
            Veiculo entity = new Veiculo("Hatchback", Marca.MERCEDES, "A200", "Completo", new BigDecimal("250000"));
            entity.setId(100L);

            VeiculoResponseDTO dto = mapper.toResponseDTO(entity);

            assertEquals(100L, dto.id());
            assertEquals("Hatchback", dto.descricao());
            assertEquals(Marca.MERCEDES, dto.marca());
            assertEquals("A200", dto.modelo());
            assertEquals("Completo", dto.opcionais());
            assertEquals(new BigDecimal("250000"), dto.valor());
        }
    }

    @Nested
    @DisplayName("Conversão Bidirecional")
    class ConversaoBidirecional {

        @Test
        @DisplayName("Deve manter consistência na conversão Ida e Volta")
        void deveManterConsistenciaNaConversao() {
            VeiculoRequestDTO originalDTO = new VeiculoRequestDTO(
                "Teste consistency",
                Marca.OUTROS,
                "Modelo X",
                "Opcionais Y",
                new BigDecimal("99999")
            );

            Veiculo entity = mapper.toEntity(originalDTO);
            VeiculoResponseDTO resultDTO = mapper.toResponseDTO(entity);

            assertEquals(originalDTO.descricao(), resultDTO.descricao());
            assertEquals(originalDTO.marca(), resultDTO.marca());
            assertEquals(originalDTO.modelo(), resultDTO.modelo());
            assertEquals(originalDTO.opcionais(), resultDTO.opcionais());
            assertEquals(originalDTO.valor(), resultDTO.valor());
        }
    }
}
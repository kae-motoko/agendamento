package com.desafio.agendamento.adapters.in.controller;

import com.desafio.agendamento.adapters.in.controller.dtos.AgendamentoRequest;
import com.desafio.agendamento.adapters.in.controller.dtos.AtualizarStatusRequest;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.frameworks.spring.AgendamentoApplication;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.desafio.agendamento.TestcontainersConfiguration;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = AgendamentoApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
public class AgendamentoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Test
    @DisplayName("POST /api/v1/agendamentos - Deve criar agendamento, persistir no H2 e retornar 201")
    void criarAgendamento() throws Exception {
        AgendamentoRequest request = AgendamentoRequest.builder()
                .pacienteNome("Carlos Alberto")
                .pacienteCpf("12345678901")
                .dataAgendamento(LocalDateTime.now().plusDays(2))
                .build();

        mockMvc.perform(post("/api/v1/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").exists())
                .andExpect(jsonPath("$.data.pacienteNome").value("Carlos Alberto"))
                .andExpect(jsonPath("$.data.status").value("PENDENTE"))
                .andExpect(jsonPath("$.data.criadoEm").exists());
    }

    @Test
    @DisplayName("POST /api/v1/agendamentos - Deve falhar no Bean Validation e retornar 400")
    void criarAgendamentoFalhaValidacao() throws Exception {
        AgendamentoRequest request = AgendamentoRequest.builder()
                .pacienteNome("Jo") // Menos de 3 caracteres
                .pacienteCpf("123") // CPF invalido
                .dataAgendamento(LocalDateTime.now().plusDays(2))
                .build();

        mockMvc.perform(post("/api/v1/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("AGENDAMENTO_INVALIDO"))
                .andExpect(jsonPath("$.mensagem").exists());
    }

    @Test
    @DisplayName("PATCH /api/v1/agendamentos/{id}/status - Deve falhar ao cancelar sem observacao com 422")
    void atualizarStatusFalhaSemObservacao() throws Exception {

        AgendamentoRequest createRequest = AgendamentoRequest.builder()
                .pacienteNome("Fernando Pessoa")
                .pacienteCpf("05609224187") // Utilizando um CPF válido
                .dataAgendamento(LocalDateTime.now().plusDays(2))
                .build();

        String responseString = mockMvc.perform(post("/api/v1/agendamentos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String idGerado = objectMapper.readTree(responseString).get("data").get("id").asText();

        AtualizarStatusRequest patchRequest = AtualizarStatusRequest.builder()
                .status(Status.CANCELADO)
                .observacao("") // Regra de negócio: falta observação obrigatória
                .build();

        mockMvc.perform(patch("/api/v1/agendamentos/" + idGerado + "/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patchRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("CAMPO_OBSERVACAO_INVALIDO"));    }
}

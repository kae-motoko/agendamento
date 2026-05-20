package com.desafio.agendamento.usecases.impl;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListarAgendamentosUseCaseImplTest {

    @Mock
    private AgendamentoRepositoryPort repository;

    @InjectMocks
    private ListarAgendamentosUseCaseImpl useCase;

    @Test
    @DisplayName("Deve listar agendamentos com sucesso sem filtro de status")
    void deveListarAgendamentosSemFiltro() {

        int pagina = 0;
        int tamanho = 10;
        Status status = null;

        Agendamento agendamento1 = new Agendamento();
        agendamento1.setId(UUID.randomUUID());
        agendamento1.setPacienteNome("João Silva");

        Agendamento agendamento2 = new Agendamento();
        agendamento2.setId(UUID.randomUUID());
        agendamento2.setPacienteNome("Maria Sousa");

        List<Agendamento> mockList = List.of(agendamento1, agendamento2);

        when(repository.listarPorFiltro(pagina, tamanho, status)).thenReturn(mockList);

        List<Agendamento> resultado = useCase.executar(pagina, tamanho, status);

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("João Silva", resultado.get(0).getPacienteNome());
        assertEquals("Maria Sousa", resultado.get(1).getPacienteNome());

        verify(repository, times(1)).listarPorFiltro(pagina, tamanho, status);
    }

    @Test
    @DisplayName("Deve listar agendamentos filtrando por status com sucesso")
    void deveListarAgendamentosComFiltroDeStatus() {
        int pagina = 0;
        int tamanho = 5;
        Status status = Status.PENDENTE;

        Agendamento agendamento = new Agendamento();
        agendamento.setId(UUID.randomUUID());
        agendamento.setPacienteNome("Pedro Gomes");
        agendamento.setStatus(Status.PENDENTE);

        when(repository.listarPorFiltro(pagina, tamanho, status)).thenReturn(List.of(agendamento));

        List<Agendamento> resultado = useCase.executar(pagina, tamanho, status);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Pedro Gomes", resultado.getFirst().getPacienteNome());
        assertEquals(Status.PENDENTE, resultado.getFirst().getStatus());

        verify(repository, times(1)).listarPorFiltro(pagina, tamanho, status);
    }

    @Test
    @DisplayName("Deve retornar uma lista vazia quando não houver agendamentos")
    void deveRetornarListaVaziaQuandoNaoHouverAgendamentos() {
        int pagina = 0;
        int tamanho = 10;
        Status status = null;

        when(repository.listarPorFiltro(pagina, tamanho, status)).thenReturn(Collections.emptyList());

        List<Agendamento> resultado = useCase.executar(pagina, tamanho, status);

        assertNotNull(resultado);
        assertEquals(0, resultado.size(), "A lista retornada deve ser vazia");

        verify(repository, times(1)).listarPorFiltro(pagina, tamanho, status);
    }
}
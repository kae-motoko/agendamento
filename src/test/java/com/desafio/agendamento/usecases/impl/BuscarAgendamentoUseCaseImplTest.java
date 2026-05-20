package com.desafio.agendamento.usecases.impl;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.frameworks.exceptions.AgendamentoException;
import com.desafio.agendamento.frameworks.exceptions.ErrorCode;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BuscarAgendamentoUseCaseImplTest {

    @Mock
    private AgendamentoRepositoryPort repository;

    @InjectMocks
    private BuscarAgendamentoUseCaseImpl useCase;

    @Test
    @DisplayName("Deve retornar agendamento com sucesso dado o Id existente")
    void deveRetornarAgendamentoPorIdComSucesso() {

        UUID id = UUID.randomUUID();
        Agendamento agendamento = new Agendamento();
        agendamento.setId(id);
        agendamento.setStatus(Status.PENDENTE);
        agendamento.setDataAgendamento(LocalDateTime.now().plusDays(1));
        agendamento.setPacienteNome("João Silva");

        when(repository.buscarPorId(id)).thenReturn(Optional.of(agendamento));

        Agendamento resultado = useCase.executar(id);

        assertNotNull(resultado);
        assertEquals(id, resultado.getId());
        assertEquals("João Silva", resultado.getPacienteNome());

        verify(repository, times(1)).buscarPorId(id);
    }

    @Test
    @DisplayName("Deve lançar AgendamentoException quando o ID não for encontrado")
    void deveLancarExcecaoQuandoAgendamentoNaoExistir() {
        UUID id = UUID.randomUUID();

        when(repository.buscarPorId(id)).thenReturn(Optional.empty());

        AgendamentoException exception = assertThrows(AgendamentoException.class, () -> useCase.executar(id));

        assertEquals(ErrorCode.AGENDAMENTO_INEXISTENTE, exception.getCodigo());
        assertEquals("O agendamento não existe", exception.getMessage());

        verify(repository, times(1)).buscarPorId(id);
    }
}

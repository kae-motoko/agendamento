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

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AtualizarStatusUseCaseImplTest {

    @Mock
    private AgendamentoRepositoryPort repository;

    @InjectMocks
    private AtualizarStatusUseCaseImpl useCase;

    @Test
    @DisplayName("Deve lançar exceção se tentar alterar agendamento que já está CANCELADO")
    void naoDeveAlterarAgendamentoJaCancelado() {
        UUID id = UUID.randomUUID();
        Agendamento agendamento = new Agendamento();
        agendamento.setStatus(Status.CANCELADO);

        when(repository.buscarPorId(id)).thenReturn(Optional.of(agendamento));

        AgendamentoException ex = assertThrows(AgendamentoException.class,
                () -> useCase.executar(id, Status.CONFIRMADO, null));

        assertEquals(ErrorCode.AGENDAMENTO_INVALIDO, ex.getCodigo());
        verify(repository, never()).salvar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção ao cancelar agendamento sem enviar observação")
    void naoDeveCancelarSemObservacao() {
        UUID id = UUID.randomUUID();
        Agendamento agendamento = new Agendamento();
        agendamento.setStatus(Status.PENDENTE);

        when(repository.buscarPorId(id)).thenReturn(Optional.of(agendamento));

        AgendamentoException ex = assertThrows(AgendamentoException.class,
                () -> useCase.executar(id, Status.CANCELADO, "   ")); // Observação em branco

        assertEquals(ErrorCode.CAMPO_OBSERVACAO_INVALIDO, ex.getCodigo());
        verify(repository, never()).salvar(any());
    }

    @Test
    @DisplayName("Deve atualizar status com sucesso")
    void deveAtualizarStatusComSucesso() {
        UUID id = UUID.randomUUID();
        Agendamento agendamento = new Agendamento();
        agendamento.setStatus(Status.PENDENTE);

        when(repository.buscarPorId(id)).thenReturn(Optional.of(agendamento));
        when(repository.salvar(any())).thenAnswer(i -> i.getArgument(0));

        Agendamento resultado = useCase.executar(id, Status.CONFIRMADO, "Tudo certo");

        assertEquals(Status.CONFIRMADO, resultado.getStatus());
        assertEquals("Tudo certo", resultado.getObservacao());
        verify(repository, times(1)).salvar(agendamento);
    }
}

package com.desafio.agendamento.usecases.impl;


import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.frameworks.exceptions.AgendamentoException;
import com.desafio.agendamento.frameworks.exceptions.ErrorCode;
import com.desafio.agendamento.usecases.ports.out.AgendamentoEventPort;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CriarAgendamentoUseCaseImplTest {
    @Mock
    private AgendamentoRepositoryPort repository;

    @Mock
    private AgendamentoEventPort eventPublisher;

    @InjectMocks
    private CriarAgendamentoUseCaseImpl useCase;


    @Test
    @DisplayName("Deve criar agendamento com sucesso e publicar evento")
    void deveCriarAgendamentoComSucesso() {

        Agendamento agendamento = new Agendamento();
        agendamento.setDataAgendamento(LocalDateTime.now().plusDays(1));
        agendamento.setPacienteNome("João Silva");
        agendamento.setPacienteCpf("124.980.550-37");

        when(repository.salvar(any(Agendamento.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Agendamento resultado = useCase.executar(agendamento);

        assertEquals(Status.PENDENTE, resultado.getStatus());
        assertNotNull(resultado.getCriadoEm());
        verify(repository, times(1)).salvar(agendamento);
        verify(eventPublisher, times(1)).publicarAgendamento(agendamento);
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar criar agendamento no passado")
    void naoDeveCriarAgendamentoNoPassado() {

        Agendamento agendamento = new Agendamento();
        agendamento.setDataAgendamento(LocalDateTime.now().minusDays(1)); // Data no passado

        AgendamentoException exception = assertThrows(AgendamentoException.class, () -> useCase.executar(agendamento));
        assertEquals(ErrorCode.AGENDAMENTO_INVALIDO, exception.getCodigo());

        verify(repository, never()).salvar(any());
        verify(eventPublisher, never()).publicarAgendamento(any());
    }

}

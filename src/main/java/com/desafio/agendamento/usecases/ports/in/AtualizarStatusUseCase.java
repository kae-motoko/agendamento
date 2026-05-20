package com.desafio.agendamento.usecases.ports.in;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;

import java.util.UUID;

public interface AtualizarStatusUseCase {
    Agendamento executar(UUID id, Status status, String observacao);
}

package com.desafio.agendamento.usecases.ports.in;

import com.desafio.agendamento.entities.Agendamento;

public interface CriarAgendamentoUseCase {
    Agendamento executar(Agendamento agendamento);
}

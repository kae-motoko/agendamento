package com.desafio.agendamento.usecases.ports.out;

import com.desafio.agendamento.entities.Agendamento;

public interface AgendamentoEventPort {
    void publicarAgendamento(Agendamento agendamento);
}

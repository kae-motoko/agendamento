package com.desafio.agendamento.usecases.ports.in;


import com.desafio.agendamento.entities.Agendamento;

import java.util.UUID;

public interface BuscarAgendamentoUseCase {
    Agendamento executar(UUID id);
}

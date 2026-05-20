package com.desafio.agendamento.usecases.ports.in;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;

import java.util.List;

public interface ListarAgendamentoUseCase {
    List<Agendamento> executar(int pagina, int tamanho, Status status);

}

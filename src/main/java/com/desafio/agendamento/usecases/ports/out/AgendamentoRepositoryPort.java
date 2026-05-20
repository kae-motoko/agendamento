package com.desafio.agendamento.usecases.ports.out;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AgendamentoRepositoryPort {
    Agendamento salvar(Agendamento agendamento);
    List<Agendamento> listarPorFiltro(int pagina, int tamanho, Status status);
    Optional<Agendamento> buscarPorId(UUID id);
//    Agendamento atualizarStatus(UUID id, Status status);
}

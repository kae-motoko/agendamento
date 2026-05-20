package com.desafio.agendamento.usecases.impl;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.usecases.ports.in.ListarAgendamentoUseCase;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarAgendamentosUseCaseImpl implements ListarAgendamentoUseCase {

    private final AgendamentoRepositoryPort repository;

    @Override
    public List<Agendamento> executar(int pagina, int tamanho, Status status) {
        return repository.listarPorFiltro(pagina, tamanho, status);
    }
}

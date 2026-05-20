package com.desafio.agendamento.usecases.impl;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.frameworks.exceptions.AgendamentoException;
import com.desafio.agendamento.frameworks.exceptions.ErrorCode;
import com.desafio.agendamento.usecases.ports.in.BuscarAgendamentoUseCase;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BuscarAgendamentoUseCaseImpl implements BuscarAgendamentoUseCase {

    private final AgendamentoRepositoryPort repository;

    @Override
    public Agendamento executar(UUID id) {
        Optional<Agendamento> agendamento = repository.buscarPorId(id);

        if (agendamento.isEmpty()) {
            throw new AgendamentoException(ErrorCode.AGENDAMENTO_INEXISTENTE, "O agendamento não existe");
        }

        return agendamento.get();
    }
}

package com.desafio.agendamento.usecases.impl;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.frameworks.exceptions.AgendamentoException;
import com.desafio.agendamento.frameworks.exceptions.ErrorCode;
import com.desafio.agendamento.usecases.ports.in.CriarAgendamentoUseCase;
import com.desafio.agendamento.usecases.ports.out.AgendamentoEventPort;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CriarAgendamentoUseCaseImpl implements CriarAgendamentoUseCase {

    private final AgendamentoRepositoryPort repository;
    private final AgendamentoEventPort eventPublisher;

    @Override
    public Agendamento executar(Agendamento agendamento) {

        // Não é possível criar um agendamento com dataAgendamento no passado
        if (agendamento.getDataAgendamento().isBefore(LocalDateTime.now())) {
            throw new AgendamentoException(ErrorCode.AGENDAMENTO_INVALIDO, "A data do agendamento não pode ser no passado.");
        }

        agendamento.setCriadoEm(LocalDateTime.now());
        agendamento.setStatus(Status.PENDENTE);

        // passa a entidade de dominio para a porta de saida
        // O adapter da persistencia que vai lidar com o banco de dados
        Agendamento agendamentoSalvo = repository.salvar(agendamento);

        eventPublisher.publicarAgendamento(agendamentoSalvo);

        return agendamentoSalvo;
    }
}

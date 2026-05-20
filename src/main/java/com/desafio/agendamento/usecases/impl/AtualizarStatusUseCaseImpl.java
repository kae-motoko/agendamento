package com.desafio.agendamento.usecases.impl;

import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.frameworks.exceptions.AgendamentoException;
import com.desafio.agendamento.frameworks.exceptions.ErrorCode;
import com.desafio.agendamento.usecases.ports.in.AtualizarStatusUseCase;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AtualizarStatusUseCaseImpl implements AtualizarStatusUseCase {

    private final AgendamentoRepositoryPort repository;

    @Override
    public Agendamento executar(UUID id, Status status, String observacao) {

        Agendamento agendamento = repository.buscarPorId(id)
                .orElseThrow(() -> new AgendamentoException(ErrorCode.AGENDAMENTO_INEXISTENTE, "Agendamento não encontrado"));

        // Não é possível alterar o status de um agendamento CANCELADO
        if (agendamento.getStatus() == Status.CANCELADO) {
            throw new AgendamentoException(ErrorCode.AGENDAMENTO_INVALIDO, "Agendamento com status CANCELADO nao pode ser atualizado");
        }

        // Ao cancelar um agendamento, o campo observacao deve ser informado obrigatoriamente
        if (status == Status.CANCELADO && (observacao == null || observacao.isBlank())) {
            throw new AgendamentoException(ErrorCode.CAMPO_OBSERVACAO_INVALIDO, "Ao cancelar um agendamento, o campo observação é obrigatório.");
        }

        agendamento.setStatus(status);
        agendamento.setObservacao(observacao);
        return repository.salvar(agendamento);

    }
}

package com.desafio.agendamento.adapters.out.messaging;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record AgendamentoEvent(UUID id,
                               String pacienteNome,
                               LocalDateTime dataAgendamento) {
}

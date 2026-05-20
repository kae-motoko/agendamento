package com.desafio.agendamento.adapters.in.controller.dtos;

import com.desafio.agendamento.entities.Status;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record AgendamentoResponse(UUID id, String pacienteNome, String pacienteCpf, LocalDateTime dataAgendamento, Status status, String observacao, LocalDateTime criadoEm) {
}

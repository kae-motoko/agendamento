package com.desafio.agendamento.adapters.in.controller.dtos;

import com.desafio.agendamento.entities.Status;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record AtualizarStatusRequest(@NotNull(message = "O novo status é obrigatório")
                                     Status status,
                                     // Obrigatoria SOMENTE SE o novo status for CANCELADO
                                     String observacao) {
}

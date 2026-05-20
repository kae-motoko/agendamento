package com.desafio.agendamento.adapters.in.controller.dtos;

import com.desafio.agendamento.entities.Status;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record AgendamentoRequest(@NotBlank @Size(min = 3, message = "O nome deve conter ao menos 3 caracteres") String pacienteNome,
                                 @NotBlank(message = "O CPF é obrigatório") @Pattern(regexp = "^\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}$", message = "O CPF deve conter exatamente 11 dígitos numéricos")
                                 String pacienteCpf, LocalDateTime dataAgendamento,
                                 @Nullable
                                 Status status, String observacao) {
}

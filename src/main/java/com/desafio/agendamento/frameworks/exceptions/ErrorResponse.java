package com.desafio.agendamento.frameworks.exceptions;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ErrorResponse(String codigo,
                            String mensagem,
                            LocalDateTime timestamp) {
}

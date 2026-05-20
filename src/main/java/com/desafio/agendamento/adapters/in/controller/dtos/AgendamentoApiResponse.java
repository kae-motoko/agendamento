package com.desafio.agendamento.adapters.in.controller.dtos;

import java.time.LocalDateTime;

/**
 * Envelope padronizado para respostas de sucesso da API
 * @param <T> O tipo de dado que será retornado (AgendamentoResponse, List, etc)
 */
public record AgendamentoApiResponse<T>(
        T data,
        String message,
        LocalDateTime timestamp
) {
    public AgendamentoApiResponse(T data, String message) {
        this(data, message, LocalDateTime.now());
    }
}
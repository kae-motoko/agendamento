package com.desafio.agendamento.frameworks.exceptions;

import lombok.Getter;

@Getter
public class AgendamentoException extends RuntimeException{
    private final ErrorCode codigo;

    public AgendamentoException(ErrorCode codigo, String mensagem) {
        super(mensagem);
        this.codigo = codigo;
    }

}

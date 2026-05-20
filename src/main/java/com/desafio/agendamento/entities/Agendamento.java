package com.desafio.agendamento.entities;

import com.desafio.agendamento.frameworks.exceptions.AgendamentoException;
import com.desafio.agendamento.frameworks.exceptions.ErrorCode;

import java.time.LocalDateTime;
import java.util.UUID;

public class Agendamento {
    private UUID id;
    private String pacienteNome;
    private String pacienteCpf;
    private LocalDateTime dataAgendamento;
    private Status status;
    private String observacao;
    private LocalDateTime criadoEm;

    public Agendamento() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getPacienteNome() {
        return pacienteNome;
    }

    public void setPacienteNome(String pacienteNome) {
        this.pacienteNome = pacienteNome;
    }

    public void setPacienteCpf(String pacienteCpf) {

        if (pacienteCpf == null || !pacienteCpf.matches("^\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}$")) {
            throw new AgendamentoException(ErrorCode.CPF_INVALIDO, "O CPF informado possui um formato inválido.");
        }

        this.pacienteCpf = pacienteCpf.replaceAll("[.-]", "");
    }

    public String getPacienteCpf() {
        return pacienteCpf;
    }

    public LocalDateTime getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(LocalDateTime dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }
}

package com.desafio.agendamento.adapters.out.persistence;

import com.desafio.agendamento.entities.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.UUID;

@EntityListeners(org.springframework.data.jpa.domain.support.AuditingEntityListener.class)
@Entity
@Table(name = "agendamentos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AgendamentoEntityJPA {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String pacienteNome;
    private String pacienteCpf;
    private LocalDateTime dataAgendamento;
    private Status status;
    private String observacao;

    @CreatedDate
    private LocalDateTime criadoEm;
}

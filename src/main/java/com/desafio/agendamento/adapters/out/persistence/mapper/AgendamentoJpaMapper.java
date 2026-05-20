package com.desafio.agendamento.adapters.out.persistence.mapper;

import com.desafio.agendamento.adapters.out.persistence.AgendamentoEntityJPA;
import com.desafio.agendamento.entities.Agendamento;
import org.mapstruct.Mapper;

// Mapeamenot dominio -> entidade jpa
@Mapper(componentModel = "spring")
public interface AgendamentoJpaMapper {
    AgendamentoEntityJPA toJpaEntity(Agendamento domain);

    Agendamento toDomain(AgendamentoEntityJPA jpaEntity);
}

package com.desafio.agendamento.adapters.in.controller.mapper;

import com.desafio.agendamento.adapters.in.controller.dtos.AgendamentoRequest;
import com.desafio.agendamento.adapters.in.controller.dtos.AgendamentoResponse;
import com.desafio.agendamento.entities.Agendamento;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

// Mapeamento DTO -> Dominio
@Mapper(componentModel = "spring")
public interface AgendamentoDTOMapper {
    // Ignora campos que o domínio/banco vai gerar ou controlar
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "criadoEm", ignore = true)
    Agendamento toDomain(AgendamentoRequest request);

    AgendamentoResponse toResponse(Agendamento agendamento);
}

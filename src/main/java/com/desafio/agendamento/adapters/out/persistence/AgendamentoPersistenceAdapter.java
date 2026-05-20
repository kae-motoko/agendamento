package com.desafio.agendamento.adapters.out.persistence;

import com.desafio.agendamento.adapters.out.persistence.mapper.AgendamentoJpaMapper;
import com.desafio.agendamento.adapters.out.persistence.repository.AgendamentoSpringDataRepository;
import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.frameworks.exceptions.AgendamentoException;
import com.desafio.agendamento.frameworks.exceptions.ErrorCode;
import com.desafio.agendamento.usecases.ports.out.AgendamentoRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@RequiredArgsConstructor
public class AgendamentoPersistenceAdapter implements AgendamentoRepositoryPort {

    private final AgendamentoSpringDataRepository repository;
    private final AgendamentoJpaMapper mapper;

    @Override
    public Agendamento salvar(Agendamento agendamento) {
        var jpaEntity = mapper.toJpaEntity(agendamento);

        var savedEntity = repository.save(jpaEntity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    public List<Agendamento> listarPorFiltro(int pagina, int tamanho, Status status) {

        Pageable pageable = PageRequest.of(pagina, tamanho);

        Page<AgendamentoEntityJPA> jpaEntities;
        if (status != null) {
            jpaEntities = repository.findByStatus(pageable, status);
        } else {
            jpaEntities = repository.findAll(pageable);
        }
        return jpaEntities.stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Agendamento> buscarPorId(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }
}

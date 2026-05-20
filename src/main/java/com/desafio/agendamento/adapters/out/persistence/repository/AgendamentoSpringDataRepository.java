package com.desafio.agendamento.adapters.out.persistence.repository;

import com.desafio.agendamento.adapters.out.persistence.AgendamentoEntityJPA;
import com.desafio.agendamento.entities.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AgendamentoSpringDataRepository extends JpaRepository<AgendamentoEntityJPA, UUID> {
    Page<AgendamentoEntityJPA> findByStatus(Pageable pageable, Status status);
}

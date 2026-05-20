package com.desafio.agendamento.adapters.out.messaging;


import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.frameworks.config.KafkaProperties;
import com.desafio.agendamento.usecases.ports.out.AgendamentoEventPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventPublisherAdapter implements AgendamentoEventPort {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final KafkaProperties kafkaProperties;

    @Override
    public void publicarAgendamento(Agendamento agendamento) {
        AgendamentoEvent evento = new AgendamentoEvent(
                agendamento.getId(),
                agendamento.getPacienteNome(),
                agendamento.getDataAgendamento()
        );

        // id como key no kafka
        kafkaTemplate.send(kafkaProperties.topicoAgendamentoCriado(), agendamento.getId().toString(), evento)
                .whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Evento agendamento-criado publicado com sucesso. ID: {}", agendamento.getId());
                    } else {
                        log.error("Falha ao publicar evento para o agendamento ID: {}", agendamento.getId(), ex);
                    }
                });
    }
}

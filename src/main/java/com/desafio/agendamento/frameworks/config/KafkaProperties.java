package com.desafio.agendamento.frameworks.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.kafka")
public record KafkaProperties(String topicoAgendamentoCriado) {
}

package com.desafio.agendamento.frameworks.spring;

import com.desafio.agendamento.frameworks.config.KafkaProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.desafio.agendamento")
@EnableJpaAuditing
@EnableConfigurationProperties(KafkaProperties.class)
@EnableJpaRepositories(basePackages = "com.desafio.agendamento.adapters.out.persistence.repository")
@EntityScan(basePackages = "com.desafio.agendamento.adapters.out.persistence")
public class AgendamentoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgendamentoApplication.class, args);
	}

}

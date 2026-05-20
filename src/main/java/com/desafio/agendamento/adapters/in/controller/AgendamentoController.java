package com.desafio.agendamento.adapters.in.controller;

import com.desafio.agendamento.adapters.in.controller.dtos.AgendamentoApiResponse;
import com.desafio.agendamento.adapters.in.controller.dtos.AgendamentoRequest;
import com.desafio.agendamento.adapters.in.controller.dtos.AgendamentoResponse;
import com.desafio.agendamento.adapters.in.controller.dtos.AtualizarStatusRequest;
import com.desafio.agendamento.adapters.in.controller.mapper.AgendamentoDTOMapper;
import com.desafio.agendamento.entities.Agendamento;
import com.desafio.agendamento.entities.Status;
import com.desafio.agendamento.usecases.ports.in.AtualizarStatusUseCase;
import com.desafio.agendamento.usecases.ports.in.BuscarAgendamentoUseCase;
import com.desafio.agendamento.usecases.ports.in.CriarAgendamentoUseCase;
import com.desafio.agendamento.usecases.ports.in.ListarAgendamentoUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/agendamentos")
@Tag(name = "Agendamentos", description = "Gerenciamento de agendamentos domiciliares")
@RequiredArgsConstructor
@Validated
public class AgendamentoController {

    // Interfaces de use cases
    private final CriarAgendamentoUseCase criarAgendamentoUseCase;
    private final BuscarAgendamentoUseCase buscarAgendamentoUseCase;
    private final ListarAgendamentoUseCase listarAgendamentoUseCase;
    private final AtualizarStatusUseCase atualizarStatusUseCase;

    // Mapeadores
    private final AgendamentoDTOMapper mapper;


    @Operation(summary = "Cria um novo agendamento")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Agendamento criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação nos dados enviados")
    })
    @PostMapping
    public ResponseEntity<AgendamentoApiResponse> criarAgendamento(
            @Parameter(description = "Dados do agendamento para criar", required = true)
            @Valid @RequestBody AgendamentoRequest request) {

        Agendamento agendamentoCriado = criarAgendamentoUseCase.executar(mapper.toDomain(request));

        AgendamentoApiResponse response = new AgendamentoApiResponse(
                mapper.toResponse(agendamentoCriado),
                "Agendamento criado com sucesso"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<AgendamentoApiResponse> listarAgendamentos(
            @RequestParam(defaultValue = "0") @Min(0) int pagina,
            @RequestParam(defaultValue = "10") @Min(1) int tamanho,
            @RequestParam(required = false) Status status) {

        List<Agendamento> agendamentos = listarAgendamentoUseCase.executar(pagina, tamanho, status);
        List<AgendamentoResponse> agendamentosResponse = agendamentos.stream().map(mapper::toResponse).collect(Collectors.toList());

        AgendamentoApiResponse response = new AgendamentoApiResponse(
                agendamentosResponse,
                "Listagem de agendamentos recuperada com sucesso"
        );

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Busca um agendamento específico pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Agendamento encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoApiResponse> buscarPorId(
            @Parameter(description = "ID do agendamento", required = true)
            @PathVariable UUID id) {

        Agendamento agendamento = buscarAgendamentoUseCase.executar(id);

        AgendamentoApiResponse response = new AgendamentoApiResponse(
                mapper.toResponse(agendamento),
                "Agendamento encontrado com sucesso"
        );

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Atualiza status de um agendamento dado o ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Agendamento atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação nos dados enviados"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @PatchMapping("/{id}/status")
    public ResponseEntity<AgendamentoApiResponse> atualizarStatus(
            @Parameter(description = "ID do agendamento para atualizar", required = true)
            @PathVariable UUID id,
            @Parameter(description = "Dados para atualização de status", required = true)
            @Valid @RequestBody AtualizarStatusRequest request) {

        Agendamento agendamento = atualizarStatusUseCase.executar(id, request.status(), request.observacao());

        AgendamentoApiResponse response = new AgendamentoApiResponse(
                mapper.toResponse(agendamento),
                "Status do agendamento atualizado com sucesso"
        );

        return ResponseEntity.ok(response);
    }


}

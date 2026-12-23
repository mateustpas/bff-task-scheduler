package dev.mateustpas.bff_task_scheduler.controller;

import dev.mateustpas.bff_task_scheduler.business.TarefasService;
import dev.mateustpas.bff_task_scheduler.business.dto.in.TarefasDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.out.TarefasDTOResponse;
import dev.mateustpas.bff_task_scheduler.business.enums.StatusNotificacaoEnum;
import dev.mateustpas.bff_task_scheduler.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Cadastra Tarefas de usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    @Operation(summary = "Salvar Tarefas de Usuários", description = "Cria uma nova tarefa")
    @ApiResponse(responseCode = "200", description = "Tarefa salva com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<TarefasDTOResponse> gravarTarefas (@RequestBody TarefasDTORequest dto,
                                                             @RequestHeader(value = "Authorization",required = false) String token) {
        return ResponseEntity.ok(tarefasService.gravarTarefa(token, dto));
    }

    @GetMapping("/eventos")
    @Operation(summary = "Buscar Lista de Tarefas por Período", description = "Busca tarefas cadastradas por período")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<List<TarefasDTOResponse>> buscaListaDeTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader(name = "Authorization", required=false) String token)
    {
        return ResponseEntity.ok(tarefasService.buscaTarefasAgendadasPorPeriodo(dataInicial,dataFinal,token));
    }

    @GetMapping
    @Operation(summary = "Buscar Lista de Tarefas de Usuários por Email", description = "Busca tarefas cadastradas por email")
    @ApiResponse(responseCode = "200", description = "Tarefas encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Email não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não encontrado")
    public ResponseEntity<List<TarefasDTOResponse>> buscaTarefasPorEmail(@RequestHeader(name = "Authorization", required=false) String token) {
        return ResponseEntity.ok(tarefasService.buscaTarefasPorEmail(token));
    }

    @DeleteMapping
    @Operation(summary = "Deletar Tarefas por ID", description = "Remove uma tarefa pelo identificador")
    @ApiResponse(responseCode = "200", description = "Tarefa removida com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Identificador(ID) da tarefa não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não encontrado")
    public ResponseEntity<Void> deletaTarefaPorId(@RequestParam("id") String id,
                                                  @RequestHeader(name = "Authorization", required=false) String token) {
        tarefasService.deletaTarefaPorId(id,token);
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Alterar o Status de uma Tarefa por ID", description = "Muda o status de uma tarefa pelo identificador")
    @ApiResponse(responseCode = "200", description = "Status da tarefa alterada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Identificador(ID) da tarefa não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não encontrado")
    public ResponseEntity<TarefasDTOResponse> alteraStatusTarefa(@RequestParam("status") StatusNotificacaoEnum status,
                                                                 @RequestParam("id") String id,
                                                                 @RequestHeader(name = "Authorization", required=false) String token) {
        return ResponseEntity.ok(tarefasService.alteraStatus(status,id,token));
    }

    @PutMapping
    @Operation(summary = "Atualizar Tarefas por ID", description = "Atualiza uma tarefa pelo identificador")
    @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Identificador(ID) da tarefa não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não encontrado")
    public ResponseEntity<TarefasDTOResponse> atualizaTarefa(@RequestBody TarefasDTORequest dto,
                                                             @RequestParam("id") String id,
                                                             @RequestHeader(name = "Authorization", required=false) String token) {
        return ResponseEntity.ok(tarefasService.atualizaTarefa(dto, id,token));
    }
}

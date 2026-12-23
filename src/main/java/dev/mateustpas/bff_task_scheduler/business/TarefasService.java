package dev.mateustpas.bff_task_scheduler.business;

import dev.mateustpas.bff_task_scheduler.business.dto.in.TarefasDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.out.TarefasDTOResponse;
import dev.mateustpas.bff_task_scheduler.business.enums.StatusNotificacaoEnum;
import dev.mateustpas.bff_task_scheduler.infrastructure.client.TarefasClient;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {
    private final TarefasClient tarefasClient;

    public TarefasDTOResponse gravarTarefa(String token, TarefasDTORequest dto) {
        return tarefasClient.gravarTarefas(dto,token);
    }

    public List<TarefasDTOResponse> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal, String token) {
        return tarefasClient.buscaListaDeTarefasPorPeriodo(dataInicial,dataFinal,token);
    }

    public List<TarefasDTOResponse> buscaTarefasPorEmail(String token) {
        return tarefasClient.buscaTarefasPorEmail(token);
    }

    public void deletaTarefaPorId(String id, String token) {
        deletaTarefaPorId(id, token);
    }

    public TarefasDTOResponse alteraStatus(StatusNotificacaoEnum status, String id, String token) {
        return tarefasClient.alteraStatusTarefa(status, id, token);
    }

    public TarefasDTOResponse atualizaTarefa(TarefasDTORequest dto, String id, String token) {
        return tarefasClient.atualizaTarefa(dto, id, token);
    }





}

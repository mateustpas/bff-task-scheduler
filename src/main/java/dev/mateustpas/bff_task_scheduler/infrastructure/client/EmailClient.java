package dev.mateustpas.bff_task_scheduler.infrastructure.client;

import dev.mateustpas.bff_task_scheduler.business.dto.in.TarefasDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.out.TarefasDTOResponse;
import dev.mateustpas.bff_task_scheduler.business.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    @PostMapping
    void enviarEmail(@RequestBody TarefasDTOResponse dto);
}

package dev.mateustpas.bff_task_scheduler.business;

import dev.mateustpas.bff_task_scheduler.business.dto.out.TarefasDTOResponse;
import dev.mateustpas.bff_task_scheduler.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    public void enviaEmail(TarefasDTOResponse dto) {
        emailClient.enviarEmail(dto);
    }
}

package dev.mateustpas.bff_task_scheduler.infrastructure.client.config;

import dev.mateustpas.bff_task_scheduler.infrastructure.exceptions.BusinessException;
import dev.mateustpas.bff_task_scheduler.infrastructure.exceptions.ConflictException;
import dev.mateustpas.bff_task_scheduler.infrastructure.exceptions.ResourceNotFoundException;
import dev.mateustpas.bff_task_scheduler.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignError implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {

        switch (response.status()){
            case 409:
                return new ConflictException("ERRO: Atributo já existente!");
            case 403:
                return new ResourceNotFoundException("ERRO: Atributo não encontrado!");
            case 401:
                return new UnauthorizedException("ERRO: Usuário não autorizado!");
            default:
                return new BusinessException("ERRO: Erro das regras de servidor!");
        }
    }
}

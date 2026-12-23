package dev.mateustpas.bff_task_scheduler.infrastructure.exceptions;

public class ConflictException extends RuntimeException{

    public ConflictException(String mensagem) {super(mensagem);}
    public ConflictException(String mensagem, Throwable throwable) {super(mensagem);}

}

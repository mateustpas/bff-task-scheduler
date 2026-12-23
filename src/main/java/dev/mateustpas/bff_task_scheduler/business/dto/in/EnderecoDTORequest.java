package dev.mateustpas.bff_task_scheduler.business.dto.in;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EnderecoDTORequest {

    private String estado;
    private String cidade;
    private String rua;
    private String numero;
    private String complemento;
    private String cep;
}

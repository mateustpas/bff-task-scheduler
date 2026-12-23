package dev.mateustpas.bff_task_scheduler.business.dto.out;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EnderecoDTOResponse {

    private Long id;
    private String estado;
    private String cidade;
    private String rua;
    private String numero;
    private String complemento;
    private String cep;
}

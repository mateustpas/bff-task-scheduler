package dev.mateustpas.bff_task_scheduler.infrastructure.client;

import dev.mateustpas.bff_task_scheduler.business.dto.in.EnderecoDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.in.LoginDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.in.TelefoneDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.in.UsuarioDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.out.EnderecoDTOResponse;
import dev.mateustpas.bff_task_scheduler.business.dto.out.TelefoneDTOResponse;
import dev.mateustpas.bff_task_scheduler.business.dto.out.UsuarioDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @PostMapping
    UsuarioDTOResponse salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO);

    @PostMapping("/login")
    String login(@RequestBody LoginDTORequest usuarioDTO);

    @GetMapping
    UsuarioDTOResponse buscaUsuarioPorEmail(@RequestParam("email") String email,
                                            @RequestHeader("Authorization") String token);

    @DeleteMapping("/{email}")
    void deletaUsuarioPorEmail(@PathVariable String email,
                               @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTOResponse atualizaDadosUsuario(@RequestBody UsuarioDTORequest usuarioDTO,
                                            @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDTOResponse atualizaDadosEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                              @RequestParam("id") Long id,
                                              @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoDTOResponse cadastraEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                         @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneDTOResponse atualizaDadosTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                              @RequestParam("id") Long id,
                                              @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    TelefoneDTOResponse cadastraTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                         @RequestHeader("Authorization") String token);

}

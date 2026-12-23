package dev.mateustpas.bff_task_scheduler.business;

import dev.mateustpas.bff_task_scheduler.business.dto.in.EnderecoDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.in.LoginDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.in.TelefoneDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.in.UsuarioDTORequest;
import dev.mateustpas.bff_task_scheduler.business.dto.out.EnderecoDTOResponse;
import dev.mateustpas.bff_task_scheduler.business.dto.out.TelefoneDTOResponse;
import dev.mateustpas.bff_task_scheduler.business.dto.out.UsuarioDTOResponse;
import dev.mateustpas.bff_task_scheduler.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;


    public UsuarioDTOResponse salvaUsuario(UsuarioDTORequest usuarioDTO) {
        return usuarioClient.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginDTORequest usuarioDTO) {
        return usuarioClient.login(usuarioDTO);
    }

    public UsuarioDTOResponse buscaUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token) {
        usuarioClient.deletaUsuarioPorEmail(email,token);
    }

    public UsuarioDTOResponse atualizaDadosUsuario(String token, UsuarioDTORequest usuarioDTO) {
        return usuarioClient.atualizaDadosUsuario(usuarioDTO, token);

    }

    public EnderecoDTOResponse atualizaEnderecoUsuario(Long idEndereco, EnderecoDTORequest enderecoDTO, String token) {
        return usuarioClient.atualizaDadosEndereco(enderecoDTO, idEndereco, token);
    }

    public TelefoneDTOResponse atualizaTelefoneUsuario(Long idTelefone, TelefoneDTORequest telefoneDTO, String token) {
        return usuarioClient.atualizaDadosTelefone(telefoneDTO,idTelefone,token);
    }

    public EnderecoDTOResponse cadastraEndereco(String token, EnderecoDTORequest enderecoDTO) {
        return usuarioClient.cadastraEndereco(enderecoDTO,token);
    }

    public TelefoneDTOResponse cadastraTelefone(String token, TelefoneDTORequest telefoneDTO) {
        return usuarioClient.cadastraTelefone(telefoneDTO,token);
    }
}

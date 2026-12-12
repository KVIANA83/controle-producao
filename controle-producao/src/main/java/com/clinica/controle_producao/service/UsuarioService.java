
package com.clinica.controle_producao.service;

import java.util.Locale;

import org.springframework.stereotype.Service;

import com.clinica.controle_producao.DTO.CreateUsuarioDTO;
import com.clinica.controle_producao.DTO.LoginDTO;
import com.clinica.controle_producao.DTO.UsuarioDTO;
import com.clinica.controle_producao.exceptions.CredenciaisInvalidasException;
import com.clinica.controle_producao.exceptions.RecursoDuplicadoException;
import com.clinica.controle_producao.exceptions.ValidacaoException;
import com.clinica.controle_producao.model.Usuario;
import com.clinica.controle_producao.repositories.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Criar usuario
    public UsuarioDTO criarUsuario(CreateUsuarioDTO dto) {

        if (dto == null
                || dto.getLogin() == null || dto.getLogin().isBlank()
                || dto.getSenha() == null || dto.getSenha().isBlank()
                || dto.getFuncao() == null || dto.getFuncao().isBlank()) {

            throw new ValidacaoException("Todos os campos são obrigatórios");
        }

        String login = dto.getLogin().trim();

        usuarioRepository.findByLogin(login)
                .ifPresent(u -> {
                    throw new RecursoDuplicadoException("Login já existente");
                });

        Usuario usuario = Usuario.builder()
                .login(login)
                .funcao(dto.getFuncao().trim().toUpperCase(Locale.ROOT))
                .senha(dto.getSenha())
                .build();

        Usuario salvo = usuarioRepository.save(usuario);

        return toDTO(salvo);
    }

    // Login
    public UsuarioDTO login(LoginDTO dto) {

        if (dto == null
                || dto.getLogin() == null || dto.getLogin().isBlank()
                || dto.getSenha() == null || dto.getSenha().isBlank()) {

            throw new ValidacaoException("Login e senha são obrigatórios");
        }

        Usuario usuario = usuarioRepository.findByLogin(dto.getLogin().trim())
                .orElseThrow(() -> new CredenciaisInvalidasException(
                        "Login ou senha inválidos"));

        if (!usuario.getSenha().equals(dto.getSenha())) {
            throw new CredenciaisInvalidasException(
                    "Login ou senha inválidos");
        }

        return toDTO(usuario);
    }

    private UsuarioDTO toDTO(Usuario usuario) {
        return UsuarioDTO.builder()
                .idUsuario(usuario.getIdUsuario())
                .login(usuario.getLogin())
                .funcao(usuario.getFuncao())
                .build();
    }
}

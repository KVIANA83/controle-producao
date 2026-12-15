package com.clinica.controle_producao.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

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
                .senha(passwordEncoder.encode(dto.getSenha()))
                .build();

        Usuario salvo = usuarioRepository.save(usuario);

        return toDTO(salvo, null);
    }

    @Transactional
    public UsuarioDTO login(LoginDTO dto) {
        if (dto == null
                || dto.getLogin() == null || dto.getLogin().isBlank()
                || dto.getSenha() == null || dto.getSenha().isBlank()) {
            throw new ValidacaoException("Login e senha são obrigatórios");
        }

        Usuario usuario = usuarioRepository.findByLogin(dto.getLogin().trim())
                .orElseThrow(() -> new CredenciaisInvalidasException(
                        "Login ou senha inválidos"));

        String senhaArmazenada = usuario.getSenha();
        String senhaInformada = dto.getSenha();

        boolean senhaValida;

        System.out.println("Login encontrado: " + usuario.getLogin());
        System.out.println("Senha armazenada é BCrypt: "
                            + senhaArmazenada.startsWith("$2"));
        System.out.println("Comparação da senha: "
                            + senhaArmazenada.equals(senhaInformada));

        if (senhaArmazenada.startsWith("$2a$")
                || senhaArmazenada.startsWith("$2b$")
                || senhaArmazenada.startsWith("$2y$")) {

            senhaValida = passwordEncoder.matches(
                    senhaInformada, senhaArmazenada);

        } else {
            senhaValida = senhaArmazenada.equals(senhaInformada);

            if (senhaValida) {
                usuario.setSenha(passwordEncoder.encode(senhaInformada));
                usuarioRepository.save(usuario);
            }
        }

        if (!senhaValida) {
            throw new CredenciaisInvalidasException(
                    "Login ou senha inválidos");
        }

        String token = jwtService.gerarToken(usuario);

        return toDTO(usuario, token);
    }

    private UsuarioDTO toDTO(Usuario usuario, String token) {
        return UsuarioDTO.builder()
                .idUsuario(usuario.getIdUsuario())
                .login(usuario.getLogin())
                .funcao(usuario.getFuncao())
                .token(token)
                .build();
    }
}

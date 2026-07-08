package com.ifs.achadosperdidos.service;

import com.ifs.achadosperdidos.dto.AuthResponseDTO;
import com.ifs.achadosperdidos.dto.CadastroUsuarioRequestDTO;
import com.ifs.achadosperdidos.dto.LoginRequestDTO;
import com.ifs.achadosperdidos.dto.UsuarioResponseDTO;
import com.ifs.achadosperdidos.model.AuthToken;
import com.ifs.achadosperdidos.model.PerfilUsuario;
import com.ifs.achadosperdidos.model.Usuario;
import com.ifs.achadosperdidos.repository.AuthTokenRepository;
import com.ifs.achadosperdidos.repository.UsuarioRepository;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final int TOKEN_DIAS_VALIDADE = 7;

    private final UsuarioRepository usuarioRepository;
    private final AuthTokenRepository authTokenRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public AuthResponseDTO cadastrar(CadastroUsuarioRequestDTO dto) {
        String email = normalizarEmail(dto.email());
        if (usuarioRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("Ja existe usuario cadastrado com este email");
        }

        Usuario usuario = Usuario.builder()
                .nome(dto.nome().trim())
                .email(email)
                .senha(passwordEncoder.encode(dto.senha()))
                .curso(dto.curso())
                .perfil(PerfilUsuario.USUARIO)
                .ativo(true)
                .build();

        usuario = usuarioRepository.save(usuario);
        return criarRespostaComToken(usuario);
    }

    @Override
    @Transactional
    public AuthResponseDTO login(LoginRequestDTO dto) {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(normalizarEmail(dto.email()))
                .orElseThrow(() -> new IllegalArgumentException("Email ou senha invalidos"));

        if (!usuario.isAtivo() || !passwordEncoder.matches(dto.senha(), usuario.getSenha())) {
            throw new IllegalArgumentException("Email ou senha invalidos");
        }

        return criarRespostaComToken(usuario);
    }

    @Override
    public UsuarioResponseDTO usuarioLogado(Usuario usuario) {
        return toResponseDTO(usuario);
    }

    private AuthResponseDTO criarRespostaComToken(Usuario usuario) {
        AuthToken authToken = AuthToken.builder()
                .token(UUID.randomUUID().toString())
                .usuario(usuario)
                .expiresAt(LocalDateTime.now().plusDays(TOKEN_DIAS_VALIDADE))
                .revogado(false)
                .build();

        authTokenRepository.save(authToken);
        return new AuthResponseDTO(authToken.getToken(), "Bearer", toResponseDTO(usuario));
    }

    private UsuarioResponseDTO toResponseDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getCurso(),
                usuario.getPerfil()
        );
    }

    private String normalizarEmail(String email) {
        return email.trim().toLowerCase();
    }
}

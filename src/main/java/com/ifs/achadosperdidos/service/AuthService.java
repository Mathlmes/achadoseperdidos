package com.ifs.achadosperdidos.service;

import com.ifs.achadosperdidos.dto.AuthResponseDTO;
import com.ifs.achadosperdidos.dto.CadastroUsuarioRequestDTO;
import com.ifs.achadosperdidos.dto.LoginRequestDTO;
import com.ifs.achadosperdidos.dto.UsuarioResponseDTO;
import com.ifs.achadosperdidos.model.Usuario;

public interface AuthService {

    AuthResponseDTO cadastrar(CadastroUsuarioRequestDTO dto);

    AuthResponseDTO login(LoginRequestDTO dto);

    UsuarioResponseDTO usuarioLogado(Usuario usuario);
}

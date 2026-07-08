package com.ifs.achadosperdidos.dto;

import com.ifs.achadosperdidos.model.CursoUsuario;
import com.ifs.achadosperdidos.model.PerfilUsuario;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        CursoUsuario curso,
        PerfilUsuario perfil
) {
}

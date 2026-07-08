package com.ifs.achadosperdidos.dto;

import com.ifs.achadosperdidos.model.CursoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CadastroUsuarioRequestDTO(
        @NotBlank(message = "O nome e obrigatorio")
        @Size(min = 3, max = 120, message = "O nome deve ter entre 3 e 120 caracteres")
        String nome,

        @NotBlank(message = "O email e obrigatorio")
        @Email(message = "Email invalido")
        @Size(max = 160, message = "O email deve ter no maximo 160 caracteres")
        String email,

        @NotNull(message = "O curso e obrigatorio")
        CursoUsuario curso,

        @NotBlank(message = "A senha e obrigatoria")
        @Size(min = 6, max = 80, message = "A senha deve ter entre 6 e 80 caracteres")
        String senha
) {
}

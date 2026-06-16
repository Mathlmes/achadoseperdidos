package com.ifs.achadosperdidos.dto;

import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.TipoItem;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record ItemRequestDTO(
        @NotBlank(message = "O titulo e obrigatorio")
        @Size(min = 3, max = 100, message = "O titulo deve ter entre 3 e 100 caracteres")
        String titulo,

        @NotBlank(message = "A descricao e obrigatoria")
        @Size(max = 1000, message = "A descricao deve ter no maximo 1000 caracteres")
        String descricao,

        @NotNull(message = "O tipo e obrigatorio")
        TipoItem tipo,

        @NotNull(message = "A categoria e obrigatoria")
        CategoriaItem categoria,

        @NotBlank(message = "O local e obrigatorio")
        @Size(max = 150, message = "O local deve ter no maximo 150 caracteres")
        String local,

        @NotNull(message = "A data do ocorrido e obrigatoria")
        LocalDate dataOcorrido,

        @NotBlank(message = "O nome do contato e obrigatorio")
        @Size(max = 100, message = "O nome do contato deve ter no maximo 100 caracteres")
        String nomeContato,

        @NotBlank(message = "O telefone do contato e obrigatorio")
        @Size(max = 20, message = "O telefone do contato deve ter no maximo 20 caracteres")
        String telefoneContato,

        @Size(max = 500, message = "A URL da imagem deve ter no maximo 500 caracteres")
        String imagemUrl,

        @Size(max = 500, message = "A observacao deve ter no maximo 500 caracteres")
        String observacao
) {
}

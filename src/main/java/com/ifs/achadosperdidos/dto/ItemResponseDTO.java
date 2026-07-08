package com.ifs.achadosperdidos.dto;

import com.ifs.achadosperdidos.model.CategoriaItem;
import com.ifs.achadosperdidos.model.StatusItem;
import com.ifs.achadosperdidos.model.TipoItem;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ItemResponseDTO(
        Long id,
        String titulo,
        String descricao,
        TipoItem tipo,
        CategoriaItem categoria,
        String local,
        LocalDate dataOcorrido,
        StatusItem status,
        String nomeContato,
        String telefoneContato,
        String imagemUrl,
        String observacao,
        Long usuarioId,
        String usuarioNome,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

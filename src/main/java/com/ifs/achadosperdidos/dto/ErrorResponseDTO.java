package com.ifs.achadosperdidos.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponseDTO(
        int status,
        String erro,
        String mensagem,
        String path,
        LocalDateTime timestamp,
        List<FieldErrorDTO> campos
) {
}

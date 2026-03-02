package com.guarani.testeBackend.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoResponseDTO(
        Long id,
        String name,
        BigDecimal preco,
        Long categoriaId,
        LocalDateTime dataCadastro
) {
}

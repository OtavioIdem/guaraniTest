package com.guarani.testeBackend.application.dto;

import java.math.BigDecimal;

public record ProdutoRequestDTO(
        String nome,
        String descricao,
        BigDecimal preco,
        boolean status,
        Long categoriaId
) {
}

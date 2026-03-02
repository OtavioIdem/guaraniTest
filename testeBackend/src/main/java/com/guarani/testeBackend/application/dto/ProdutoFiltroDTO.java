package com.guarani.testeBackend.application.dto;

import java.math.BigDecimal;

public record ProdutoFiltroDTO(
        String nome,
        BigDecimal precoMin,
        BigDecimal precoMax
) {
}

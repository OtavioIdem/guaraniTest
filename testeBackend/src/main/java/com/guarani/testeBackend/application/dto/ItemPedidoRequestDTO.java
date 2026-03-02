package com.guarani.testeBackend.application.dto;

import java.math.BigDecimal;

public record ItemPedidoRequestDTO(
        Long produtoId,
        Integer quantidade,
        BigDecimal precoUnitario
) {
}

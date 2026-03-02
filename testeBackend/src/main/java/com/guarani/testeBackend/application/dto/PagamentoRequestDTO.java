package com.guarani.testeBackend.application.dto;

import com.guarani.testeBackend.application.enums.ETipoPagamento;

import java.math.BigDecimal;

public record PagamentoRequestDTO(
        Long pedidoId,
        ETipoPagamento tipo,
        BigDecimal valor,
        String codigoTransacao
) {
}

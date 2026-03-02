package com.guarani.testeBackend.application.dto;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagamentoResponseDTO(
        Long id,
        ETipoPagamento tipo,
        EStatusPagamento status,
        BigDecimal valor,
        LocalDateTime dataPagamento,
        String codigoTransacao
) {
}

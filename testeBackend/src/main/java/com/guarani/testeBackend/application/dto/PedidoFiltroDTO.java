package com.guarani.testeBackend.application.dto;

import com.guarani.testeBackend.application.enums.EStatusPedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoFiltroDTO(
        EStatusPedido status,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        BigDecimal valorMin,
        BigDecimal valorMax
) {
}

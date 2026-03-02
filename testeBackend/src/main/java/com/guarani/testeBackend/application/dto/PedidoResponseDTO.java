package com.guarani.testeBackend.application.dto;

import com.guarani.testeBackend.application.enums.EStatusPedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponseDTO(
        Long id,
        Long numeroPedido,
        LocalDateTime dataPedido,
        EStatusPedido status,
        BigDecimal valorTotal,
        BigDecimal valorFrete,
        BigDecimal desconto,
        String observacoes
) {
}

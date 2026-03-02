package com.guarani.testeBackend.application.dto;

import com.guarani.testeBackend.application.enums.EStatusPedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

public record PedidoDetalhadoResponseDTO (
        Long numeroPedido,
        LocalDateTime dataPedido,
        EStatusPedido status,
        BigDecimal valorFrete,
        BigDecimal desconto,
        String observacoes,
        Long usuarioId,
        Set<ItemPedidoRequestDTO> itens
) {
}

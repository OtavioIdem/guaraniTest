package com.guarani.testeBackend.domain.entities;

import lombok.*;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ItemPedido {
    private Long id;
    private Integer quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal subTotal;
    private Long produtoId;
    private Long pedidoId;
}

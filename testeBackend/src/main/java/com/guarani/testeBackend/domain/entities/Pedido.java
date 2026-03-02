package com.guarani.testeBackend.domain.entities;

import com.guarani.testeBackend.application.enums.EStatusPedido;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {
    private Long id;
    private Long numeroPedido;
    private LocalDateTime dataPedido;
    private EStatusPedido status;

    private BigDecimal valorTotal;
    private BigDecimal valorFrete;
    private BigDecimal desconto;
    private String observacoes;

    private Usuario usuario;
    private Set<ItemPedido> itens;
    private Pagamento pagamento;

    public void recalcularValorTotal(){
        BigDecimal totalDeItens = itens.stream()
                .map(ItemPedido::getSubTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalComDesconto = totalDeItens.subtract(desconto != null ? desconto : BigDecimal.ZERO);
        BigDecimal totalFinal = totalComDesconto.add(valorFrete != null ? valorFrete : BigDecimal.ZERO);

        this.valorTotal = totalFinal;
    }
}

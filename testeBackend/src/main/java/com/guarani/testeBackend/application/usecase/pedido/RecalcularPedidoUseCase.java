package com.guarani.testeBackend.application.usecase.pedido;

import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IItemPedidoRepository;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class RecalcularPedidoUseCase {
    private final IPedidoRepository pedidoRepository;
    private final IItemPedidoRepository itemPedidoRepository;

    public Pedido execute(Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow( () -> new RuntimeException("Pedido não encontrado") );

        pedido.getItens().forEach(itemPedido -> {
            itemPedido.setSubTotal(itemPedido.getPrecoUnitario().multiply(new BigDecimal(itemPedido.getQuantidade())));
        });

        pedido.recalcularValorTotal();

        return pedidoRepository.save(pedido);
    }
}

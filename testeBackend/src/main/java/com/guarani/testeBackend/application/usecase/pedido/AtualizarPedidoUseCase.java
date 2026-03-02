package com.guarani.testeBackend.application.usecase.pedido;

import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AtualizarPedidoUseCase {
    private final IPedidoRepository repository;

    public Pedido execute(Long id, Pedido pedido) {
        return repository.save(mapper(id, pedido));
    }

    private Pedido mapper(Long id, Pedido pedido) {
        Pedido existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        existente.setNumeroPedido(pedido.getNumeroPedido());
        existente.setDataPedido(pedido.getDataPedido());
        existente.setStatus(pedido.getStatus());
        existente.setValorFrete(pedido.getValorFrete());
        existente.setDesconto(pedido.getDesconto());
        existente.setObservacoes(pedido.getObservacoes());
        existente.setItens(pedido.getItens());

        existente.getItens().forEach(item ->
                item.setSubTotal(item.getPrecoUnitario().multiply(new BigDecimal(item.getQuantidade())))
        );

        existente.recalcularValorTotal();

        return existente;
    }
}

package com.guarani.testeBackend.application.usecase.pedido;

import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CriarPedidoUseCase {

    private final IPedidoRepository repository;

    public Pedido exeucte(Pedido pedido) {
        pedido.getItens().forEach( item ->
            item.setSubTotal(item.getPrecoUnitario().multiply(new BigDecimal(item.getQuantidade())))
        );

        pedido.recalcularValorTotal();

        return repository.save(pedido);
    }

}

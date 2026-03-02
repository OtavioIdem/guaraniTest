package com.guarani.testeBackend.domain.ports;

import com.guarani.testeBackend.domain.entities.ItemPedido;

import java.util.List;
import java.util.Optional;

public interface IItemPedidoRepository {
    List<ItemPedido> findAll();
    Optional<ItemPedido> findById(Long id);
    ItemPedido save(ItemPedido itemPedido);
    ItemPedido update(ItemPedido itemPedido);
    void delete(ItemPedido itemPedido);

    Optional<ItemPedido> findByProduto_Id(Long produtoId);
    Optional<ItemPedido> findByPedido_Id(Long pedidoId);
}

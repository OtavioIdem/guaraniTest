package com.guarani.testeBackend.infrastructure.persistence.adapters.mappers;

import com.guarani.testeBackend.domain.entities.ItemPedido;
import com.guarani.testeBackend.infrastructure.persistence.jpa.ItemPedidoEntity;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PedidoEntity;
import com.guarani.testeBackend.infrastructure.persistence.jpa.ProdutoEntity;
import org.springframework.stereotype.Component;

@Component
public class ItemMapper {
    public ItemPedido toDomain(ItemPedidoEntity entity) {
        if (entity == null) return null;

        return ItemPedido.builder()
                .id(entity.getId())
                .quantidade(entity.getQuantidade())
                .precoUnitario(entity.getPrecoUnitario())
                .subTotal(entity.getSubTotal())
                .produtoId(entity.getProduto() != null ? entity.getProduto().getId() : null)
                .pedidoId(entity.getPedido() != null ? entity.getPedido().getId() : null)
                .build();
    }

    public ItemPedidoEntity toEntity(ItemPedido itemPedido) {
        if (itemPedido == null) return null;

        ItemPedidoEntity entity = new ItemPedidoEntity();
        entity.setId(itemPedido.getId());
        entity.setQuantidade(itemPedido.getQuantidade());
        entity.setPrecoUnitario(itemPedido.getPrecoUnitario());

        if (itemPedido.getProdutoId() != null) {
            ProdutoEntity produto = new ProdutoEntity();
            produto.setId(itemPedido.getProdutoId());
            entity.setProduto(produto);
        }

        if (itemPedido.getPedidoId() != null) {
            PedidoEntity pedido = new PedidoEntity();
            pedido.setId(itemPedido.getPedidoId());
            entity.setPedido(pedido);
        }

        return entity;
    }
}

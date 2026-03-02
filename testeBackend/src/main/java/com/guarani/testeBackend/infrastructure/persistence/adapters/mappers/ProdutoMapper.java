package com.guarani.testeBackend.infrastructure.persistence.adapters.mappers;

import com.guarani.testeBackend.domain.entities.Produto;
import com.guarani.testeBackend.infrastructure.persistence.jpa.CategoriaEntity;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PedidoEntity;
import com.guarani.testeBackend.infrastructure.persistence.jpa.ProdutoEntity;

import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {
    public Produto toDomain(ProdutoEntity entity) {
        if (entity == null) return null;

        Long categoriaId = null;
        if (entity.getCategoria() != null && !entity.getCategoria().isEmpty()) {
            categoriaId = entity.getCategoria().iterator().next().getId(); // pega um elemento do Set
        }

        Long pedidosId = null;
        if (entity.getPedido() != null && !entity.getPedido().isEmpty()) {
            pedidosId = entity.getPedido().iterator().next().getId(); // pega um elemento do Set
        }

        return Produto.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .preco(entity.getPreco())
                .status(entity.isStatus())
                .dataCadastro(entity.getDataCadastro())
                .categoriaId(categoriaId)
                .pedidosId(pedidosId)
                .build();
    }

    public ProdutoEntity toEntity(Produto produto) {
        if (produto == null) return null;

        ProdutoEntity entity = new ProdutoEntity();
        entity.setId(produto.getId());
        entity.setNome(produto.getNome());
        entity.setDescricao(produto.getDescricao());
        entity.setPreco(produto.getPreco());
        entity.setStatus(produto.isStatus());
        entity.setDataCadastro(produto.getDataCadastro());

        // Categoria
        if (produto.getCategoriaId() != null) {
            CategoriaEntity categoriaEntity = new CategoriaEntity();
            categoriaEntity.setId(produto.getCategoriaId());
            entity.setCategoria(Set.of(categoriaEntity)); // Set com 1 elemento
        }

        // Pedido
        if (produto.getPedidosId() != null) {
            PedidoEntity pedidoEntity = new PedidoEntity();
            pedidoEntity.setId(produto.getPedidosId());
            entity.setPedido(Set.of(pedidoEntity)); // Set com 1 elemento
        }

        return entity;
    }
}

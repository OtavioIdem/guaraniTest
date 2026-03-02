package com.guarani.testeBackend.infrastructure.persistence.adapters;

import com.guarani.testeBackend.domain.entities.ItemPedido;
import com.guarani.testeBackend.domain.ports.IItemPedidoRepository;
import com.guarani.testeBackend.infrastructure.persistence.adapters.mappers.ItemMapper;
import com.guarani.testeBackend.infrastructure.persistence.jpa.ItemPedidoEntity;
import com.guarani.testeBackend.infrastructure.persistence.repository.ItemPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ItemPedidoAdapter implements IItemPedidoRepository {
    private final ItemPedidoRepository repository;
    private final ItemMapper mapper;

    @Override
    public List<ItemPedido> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ItemPedido> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public ItemPedido save(ItemPedido itemPedido) {
        ItemPedidoEntity repo = repository.save(mapper.toEntity(itemPedido));
        return mapper.toDomain(repo);
    }

    @Override
    public ItemPedido update(ItemPedido itemPedido) {
        ItemPedidoEntity updateData = repository.findById(itemPedido.getId())
                .orElseThrow(() -> new RuntimeException("Item do pedido nao encontrado"));

        updateData.setQuantidade(itemPedido.getQuantidade());
        updateData.setPrecoUnitario(itemPedido.getPrecoUnitario());
        updateData.setSubTotal(itemPedido.getSubTotal());

        ItemPedidoEntity repo = repository.save(updateData);
        return mapper.toDomain(repo);
    }

    @Override
    public void delete(ItemPedido itemPedido) {
        repository.deleteById(itemPedido.getId());
    }

    @Override
    public Optional<ItemPedido> findByProduto_Id(Long produtoId) {
        return repository.findByProduto_Id(produtoId)
                .map(mapper::toDomain);

    }

    @Override
    public Optional<ItemPedido> findByPedido_Id(Long pedidoId) {
        return repository.findByPedido_Id(pedidoId)
                .map(mapper::toDomain);
    }
}

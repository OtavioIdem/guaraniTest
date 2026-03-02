package com.guarani.testeBackend.infrastructure.persistence.repository;

import com.guarani.testeBackend.infrastructure.persistence.jpa.ItemPedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedidoEntity,Long> {
    Optional<ItemPedidoEntity> findByProduto_Id(Long produtoId);

    Optional<ItemPedidoEntity> findByPedido_Id(Long pedidoId);
}

package com.guarani.testeBackend.domain.ports;

import com.guarani.testeBackend.application.enums.EStatusPedido;
import com.guarani.testeBackend.domain.entities.Pedido;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IPedidoRepository {
    List<Pedido> findAll();
    Optional<Pedido> findById(long id);
    Pedido save(Pedido pedido);
    void delete(Long id);
    Pedido update(Pedido pedido);

    List<Pedido> findByStatus(EStatusPedido status);
    List<Pedido> findByUsuario(Long usuarioId);
    List<Pedido> findByDataPedido(LocalDateTime dataPedido);
}

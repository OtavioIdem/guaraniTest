package com.guarani.testeBackend.infrastructure.persistence.repository;

import com.guarani.testeBackend.application.enums.EStatusPedido;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<PedidoEntity, Long> {
    List<PedidoEntity> findByStatus(EStatusPedido status);

    List<PedidoEntity> findByUsuario_Id(Long usuarioId);

    List<PedidoEntity> findByDataPedido(LocalDateTime dataPedido);
}

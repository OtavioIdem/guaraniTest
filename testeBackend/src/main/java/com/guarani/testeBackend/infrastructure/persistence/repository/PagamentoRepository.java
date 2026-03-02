package com.guarani.testeBackend.infrastructure.persistence.repository;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PagamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PagamentoRepository extends JpaRepository<PagamentoEntity, Long> {
    Optional<PagamentoEntity> findByPedido_Id(Long pedidoId);

    List<PagamentoEntity> findByStatusPagamento(EStatusPagamento statusPagamento);

    List<PagamentoEntity> findByDescricao(ETipoPagamento descricao);

    Optional<PagamentoEntity> findByCodigoTransacao(String codigoTransacao);

    List<PagamentoEntity> findByDataPagamentoBetween(LocalDateTime inicio, LocalDateTime fim);
}

package com.guarani.testeBackend.domain.ports;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.domain.entities.Pagamento;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IPagamentoRepository {
    List<Pagamento> findAll();
    Optional<Pagamento> findById(Long id);
    Pagamento save(Pagamento pagamento);
    Pagamento update(Pagamento pagamento);
    void delete(Long id);

    Optional<Pagamento> findByPedido_Id(Long pedidoId);
    List<Pagamento> findByStatusPagamento(EStatusPagamento statusPagamento);
    List<Pagamento> findByDescricao(ETipoPagamento descricao);
    Optional<Pagamento> findByCodigoTransacao(String codigoTransacao);
    List<Pagamento> findByDataPagamento(LocalDateTime inicio, LocalDateTime fim);
}

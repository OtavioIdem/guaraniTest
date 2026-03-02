package com.guarani.testeBackend.infrastructure.persistence.adapters.mappers;

import com.guarani.testeBackend.domain.entities.Pagamento;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PagamentoEntity;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PedidoEntity;
import org.springframework.stereotype.Component;

@Component
public class PagamentoMapper {
    public Pagamento toDomain(PagamentoEntity pagamento) {
        return new Pagamento(
                pagamento.getId(),
                pagamento.getDescricao(),
                pagamento.getStatusPagamento(),
                pagamento.getValor(),
                pagamento.getDataPagamento(),
                pagamento.getCodigoTransacao(),
                pagamento.getPedido().getId()
        );
    }

    public PagamentoEntity toEntity(Pagamento pagamento) {
        PagamentoEntity entity = new PagamentoEntity();

        entity.setId(pagamento.getId());
        entity.setDescricao(pagamento.getDescricao());
        entity.setStatusPagamento(pagamento.getStatusPagamento());
        entity.setValor(pagamento.getValor());
        entity.setDataPagamento(pagamento.getDataPagamento());
        entity.setCodigoTransacao(pagamento.getCodigoTransacao());
        entity.setPedido(PedidoEntity.builder().build());

        return entity;
    }
}

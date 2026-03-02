package com.guarani.testeBackend.application.usecase.pagamento;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.domain.entities.Pagamento;

import java.time.LocalDateTime;
import java.util.UUID;

public class CartaoCreditoUseCase implements IProcessarPagamentoUseCase{

    @Override
    public ETipoPagamento getTipoPagamento() {
        return ETipoPagamento.CREDITO;
    }

    @Override
    public Pagamento processar(Pagamento pagamento) {
        if(pagamento.getValor().doubleValue() <= 0 || pagamento.getValor() == null)
            throw new RuntimeException("Valor inválido para pagamento");

        pagamento.setStatusPagamento(EStatusPagamento.PAGO);
        pagamento.setDataPagamento(LocalDateTime.now());
        pagamento.setCodigoTransacao(UUID.randomUUID().toString());

        return pagamento;
    }
}

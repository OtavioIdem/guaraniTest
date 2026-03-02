package com.guarani.testeBackend.application.usecase.pagamento;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.domain.entities.Pagamento;

import java.time.LocalDateTime;

public class TransferenciaUseCase implements  IProcessarPagamentoUseCase {
    @Override
    public ETipoPagamento getTipoPagamento() {
        return ETipoPagamento.TRANSFERENCIA;
    }

    @Override
    public Pagamento processar(Pagamento pagamento) {
        pagamento.setStatusPagamento(EStatusPagamento.PENDENTE);
        pagamento.setDataPagamento(LocalDateTime.now());

        return pagamento;
    }
}

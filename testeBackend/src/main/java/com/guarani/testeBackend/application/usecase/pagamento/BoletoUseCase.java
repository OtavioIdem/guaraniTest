package com.guarani.testeBackend.application.usecase.pagamento;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.domain.entities.Pagamento;

import java.time.LocalDateTime;
import java.util.UUID;

public class BoletoUseCase implements IProcessarPagamentoUseCase{
    @Override
    public ETipoPagamento getTipoPagamento() {
        return ETipoPagamento.BOLETO;
    }

    @Override
    public Pagamento processar(Pagamento pagamento) {
        pagamento.setStatusPagamento(EStatusPagamento.PENDENTE);
        pagamento.setCodigoTransacao("BOL-" + UUID.randomUUID());
        pagamento.setDataPagamento(LocalDateTime.now());

        return pagamento;
    }
}

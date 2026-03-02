package com.guarani.testeBackend.application.usecase.pagamento;

import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.domain.entities.Pagamento;

public interface IProcessarPagamentoUseCase {
    ETipoPagamento getTipoPagamento();
    Pagamento processar(Pagamento pagamento);
}

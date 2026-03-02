package com.guarani.testeBackend.test;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.usecase.pagamento.AtualizarStatusPagamentoUseCase;
import com.guarani.testeBackend.domain.entities.Pagamento;
import com.guarani.testeBackend.domain.ports.IPagamentoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PagamentoServiceTest {
    @Mock
    private IPagamentoRepository pagamentoRepository;

    @InjectMocks
    private AtualizarStatusPagamentoUseCase atualizarStatusPagamentoUseCase;

    @Test
    void deveAtualizarStatusPagamento(){
        Pagamento pagamento = new Pagamento();
        pagamento.setId(1L);
        pagamento.setStatusPagamento(EStatusPagamento.PENDENTE);

        when(pagamentoRepository.findById(1L))
        .thenReturn(Optional.of(pagamento));

        when(pagamentoRepository.save(any()))
        .thenReturn(pagamento);

        Pagamento atualizado = atualizarStatusPagamentoUseCase.execute(1L, EStatusPagamento.PAGO);
        assertEquals(EStatusPagamento.PAGO, atualizado.getStatusPagamento());
    }
}

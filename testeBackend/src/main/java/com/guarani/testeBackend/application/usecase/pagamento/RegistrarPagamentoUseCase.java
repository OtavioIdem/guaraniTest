package com.guarani.testeBackend.application.usecase.pagamento;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.domain.entities.Pagamento;
import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IPagamentoRepository;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RegistrarPagamentoUseCase {
    private final IPagamentoRepository repository;
    private final IPedidoRepository pedidoRepository;

    public Pagamento execute(Pagamento pagamento) {
        //verificar se o pedido existe
        Pedido pedido = pedidoRepository.findById(pagamento.getPedidoId())
                .orElseThrow(() -> new RuntimeException("Nenhum pedido encontrado"));

        if(pagamento.getValor().compareTo(pedido.getValorTotal()) > 0)
            throw new RuntimeException("Valor do pagamento maior que o valor do pedido");

        //definir data do pagamento e status inicial
        pagamento.setDataPagamento(LocalDateTime.now());
        pagamento.setStatusPagamento(EStatusPagamento.PENDENTE);

        Pagamento novoPagamento = repository.save(pagamento);

        return novoPagamento;
    }

}

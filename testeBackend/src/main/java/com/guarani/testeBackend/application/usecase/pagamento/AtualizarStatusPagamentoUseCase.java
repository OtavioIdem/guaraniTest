package com.guarani.testeBackend.application.usecase.pagamento;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.EStatusPedido;
import com.guarani.testeBackend.domain.entities.Pagamento;
import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IPagamentoRepository;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AtualizarStatusPagamentoUseCase {
    private final IPagamentoRepository repository;
    private final IPedidoRepository pedidoRepository;

    public Pagamento execute(Long id, EStatusPagamento status){
        Pagamento pagamento = repository.findById(id)
                .orElseThrow( () -> new RuntimeException("Pagamento não encontrado") );

        pagamento.setStatusPagamento(status);

        // Atualiza o pedido se o pagamento foi confirmado
        if (status == EStatusPagamento.PAGO) {
            Pedido pedido = pedidoRepository.findById(pagamento.getPedidoId())
                    .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
            pedido.setStatus(EStatusPedido.CONCLUIDO);
            pedidoRepository.save(pedido);
        }

        return repository.save(pagamento);
    }

}

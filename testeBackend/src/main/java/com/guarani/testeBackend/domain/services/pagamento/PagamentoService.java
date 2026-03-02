package com.guarani.testeBackend.domain.services.pagamento;

import com.guarani.testeBackend.application.dto.PagamentoRequestDTO;
import com.guarani.testeBackend.application.dto.PagamentoResponseDTO;
import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.application.usecase.pagamento.AtualizarStatusPagamentoUseCase;
import com.guarani.testeBackend.application.usecase.pagamento.IProcessarPagamentoUseCase;
import com.guarani.testeBackend.application.usecase.pagamento.RegistrarPagamentoUseCase;
import com.guarani.testeBackend.domain.entities.Pagamento;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PagamentoService {
    private final Map<ETipoPagamento, IProcessarPagamentoUseCase> strategy;
    private final RegistrarPagamentoUseCase registrarPagamento;
    private final AtualizarStatusPagamentoUseCase atualizarStatusPagamento;

    public PagamentoService(
            List<IProcessarPagamentoUseCase> strategyList,
            RegistrarPagamentoUseCase registrarPagamentoUseCase,
            AtualizarStatusPagamentoUseCase atualizarStatusPagamentoUseCase
    ) {
        this.strategy = strategyList.stream()
                .collect(Collectors.toMap(IProcessarPagamentoUseCase::getTipoPagamento, s -> s));
        this.registrarPagamento = registrarPagamentoUseCase;
        this.atualizarStatusPagamento = atualizarStatusPagamentoUseCase;
    }

    public Pagamento processarPagamento(Pagamento pagamento) {
        IProcessarPagamentoUseCase processarPagamento = strategy.get(pagamento.getDescricao());

        if(processarPagamento == null)
            throw new RuntimeException("Tipo de pagamento não suportado");

        return processarPagamento.processar(pagamento);
    }

    public PagamentoResponseDTO registrar(PagamentoRequestDTO data){
        Pagamento pagamento = Pagamento.builder()
                .pedidoId(data.pedidoId())
                .descricao(data.tipo())
                .valor(data.valor())
                .codigoTransacao(data.codigoTransacao())
                .build();

        Pagamento salvo = registrarPagamento.execute(pagamento);
        return mapToResponse(salvo);
    }

    public PagamentoResponseDTO atualizar(Long id, EStatusPagamento status) {
        Pagamento atualizado =  atualizarStatusPagamento.execute(id, status);
        return mapToResponse(atualizado);
    }


    private PagamentoResponseDTO mapToResponse(Pagamento pagamento) {
        return new PagamentoResponseDTO(
                pagamento.getId(),
                pagamento.getDescricao(),
                pagamento.getStatusPagamento(),
                pagamento.getValor(),
                pagamento.getDataPagamento(),
                pagamento.getCodigoTransacao()
        );
    }

}

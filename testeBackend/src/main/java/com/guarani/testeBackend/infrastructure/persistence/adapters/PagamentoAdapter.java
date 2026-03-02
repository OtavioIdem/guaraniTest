package com.guarani.testeBackend.infrastructure.persistence.adapters;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import com.guarani.testeBackend.domain.entities.Pagamento;
import com.guarani.testeBackend.domain.ports.IPagamentoRepository;
import com.guarani.testeBackend.infrastructure.persistence.adapters.mappers.PagamentoMapper;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PagamentoEntity;
import com.guarani.testeBackend.infrastructure.persistence.repository.PagamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PagamentoAdapter implements IPagamentoRepository {
    private final PagamentoRepository repository;
    private final PagamentoMapper mapper;

    @Override
    public List<Pagamento> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Pagamento> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Pagamento save(Pagamento pagamento) {
        PagamentoEntity entity = repository.save(mapper.toEntity(pagamento));
        return mapper.toDomain(entity);
    }

    @Override
    public Pagamento update(Pagamento pagamento) {
        PagamentoEntity entity = repository.save(mapper.toEntity(pagamento));
        return mapper.toDomain(entity);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Pagamento> findByPedido_Id(Long pedidoId) {
        return repository.findByPedido_Id(pedidoId)
                .map(mapper::toDomain);
    }

    @Override
    public List<Pagamento> findByStatusPagamento(EStatusPagamento statusPagamento) {
        return repository.findByStatusPagamento(statusPagamento)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Pagamento> findByDescricao(ETipoPagamento descricao) {
        return repository.findByDescricao(descricao)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Pagamento> findByCodigoTransacao(String codigoTransacao) {
        return repository.findByCodigoTransacao(codigoTransacao)
                .map(mapper::toDomain);
    }

    @Override
    public List<Pagamento> findByDataPagamento(LocalDateTime inicio, LocalDateTime fim) {
        return repository.findByDataPagamentoBetween(inicio, fim)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}

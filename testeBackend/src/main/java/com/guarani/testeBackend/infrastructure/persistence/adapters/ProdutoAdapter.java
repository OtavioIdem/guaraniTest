package com.guarani.testeBackend.infrastructure.persistence.adapters;

import com.guarani.testeBackend.domain.entities.Produto;
import com.guarani.testeBackend.domain.ports.IProdutoRepository;
import com.guarani.testeBackend.infrastructure.persistence.adapters.mappers.ProdutoMapper;
import com.guarani.testeBackend.infrastructure.persistence.jpa.ProdutoEntity;
import com.guarani.testeBackend.infrastructure.persistence.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProdutoAdapter implements IProdutoRepository {
    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;

    @Override
    public Produto save(Produto produto) {
        ProdutoEntity repo = repository.save(mapper.toEntity(produto));
        return mapper.toDomain(repo);
    }

    @Override
    public Optional<Produto> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Produto> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<Produto> findByCategoria_Id(Long categoriaId) {
        return repository.findByCategoria_Id(categoriaId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Produto> findByPedido_Id(Long pedidoId) {
        return repository.findByPedido_Id(pedidoId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Produto> findByDataCadastroBetween(LocalDateTime inicio, LocalDateTime fim) {
        return repository.findByDataCadastroBetween(inicio, fim)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Produto> findByNomeContainingIgnoreCase(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Produto> findByPrecoBetween(BigDecimal precoMin, BigDecimal precoMax) {
        return  repository.findByPrecoBetween(precoMin, precoMax)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}

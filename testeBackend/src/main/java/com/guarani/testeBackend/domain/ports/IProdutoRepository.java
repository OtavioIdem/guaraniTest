package com.guarani.testeBackend.domain.ports;

import com.guarani.testeBackend.domain.entities.Produto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IProdutoRepository {
    Produto save(Produto produto);
    Optional<Produto> findById(Long id);
    List<Produto> findAll();
    void deleteById(Long id);

    List<Produto> findByCategoria_Id(Long categoriaId);
    List<Produto> findByPedido_Id(Long pedidoId);
    List<Produto> findByDataCadastroBetween(LocalDateTime inicio, LocalDateTime fim);
    List<Produto> findByNomeContainingIgnoreCase(String nome);
    List<Produto> findByPrecoBetween(BigDecimal precoMin, BigDecimal precoMax);
}

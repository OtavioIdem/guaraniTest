package com.guarani.testeBackend.infrastructure.persistence.repository;

import com.guarani.testeBackend.domain.entities.Produto;
import com.guarani.testeBackend.infrastructure.persistence.jpa.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {
    List<ProdutoEntity> findByCategoria_Id(Long categoriaId);

    List<ProdutoEntity> findByPedido_Id(Long pedidoId);

    List<ProdutoEntity> findByDataCadastroBetween(LocalDateTime inicio, LocalDateTime fim);

    List<ProdutoEntity> findByNomeContainingIgnoreCase(String nome);

    List<ProdutoEntity> findByPrecoBetween(BigDecimal precoMin, BigDecimal precoMax);
}

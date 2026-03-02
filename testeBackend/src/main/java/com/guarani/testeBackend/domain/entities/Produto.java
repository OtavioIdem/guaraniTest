package com.guarani.testeBackend.domain.entities;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {
    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private boolean status;
    private LocalDateTime dataCadastro;
    private Long categoriaId;
    private Long pedidosId;
}


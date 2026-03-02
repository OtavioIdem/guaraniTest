package com.guarani.testeBackend.infrastructure.persistence.jpa;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagamento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagamentoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(length = 100)
    private ETipoPagamento descricao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_pagamento",nullable = false)
    private EStatusPagamento statusPagamento;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(name = "data_pagamento",nullable = false)
    private LocalDateTime dataPagamento;

    @Column(name="codigo_transacao",unique = true)
    private String codigoTransacao;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "pedido_id",
            nullable = false,
            unique = true
    )
    private PedidoEntity pedido;

    @PrePersist
    public void prePersist(){
        if(this.statusPagamento == null){
            this.statusPagamento = EStatusPagamento.PENDENTE;
        }
    }

}

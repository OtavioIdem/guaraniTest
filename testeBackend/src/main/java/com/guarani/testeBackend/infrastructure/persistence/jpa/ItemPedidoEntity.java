package com.guarani.testeBackend.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "item_pedido")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemPedidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(name="preco_unitario",nullable = false)
    private BigDecimal precoUnitario;

    @Column(name="sub_total",nullable = false)
    private BigDecimal subTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "produto_id",
            nullable = false
    )
    private ProdutoEntity produto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "pedido_id",
            nullable = false
    )
    private PedidoEntity pedido;

    @PrePersist
    @PreUpdate
    public void calcularSubTotal(){
        if (precoUnitario != null) {
            this.subTotal = precoUnitario.multiply(BigDecimal.valueOf(quantidade));
        }
    }
}
package com.guarani.testeBackend.domain.entities;

import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.application.enums.ETipoPagamento;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pagamento {
    private Long id;
    private ETipoPagamento descricao;
    private EStatusPagamento statusPagamento;
    private BigDecimal valor;
    private LocalDateTime dataPagamento;
    private String codigoTransacao;
    private Long pedidoId;
}

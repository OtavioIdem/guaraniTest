package com.guarani.testeBackend.infrastructure.persistence.adapters.mappers;

import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PedidoEntity;
import com.guarani.testeBackend.infrastructure.persistence.jpa.UsuarioEntity;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {
    private final UsuarioMapper userMapper;
    private final ItemMapper itemMapper;
    private final PagamentoMapper pagamentoMapper;

    public PedidoMapper(
            UsuarioMapper usuarioMapper,
            ItemMapper itemMapper,
            PagamentoMapper pagamentoMapper
    ){
        this.userMapper = usuarioMapper;
        this.itemMapper = itemMapper;
        this.pagamentoMapper = pagamentoMapper;
    }


    public Pedido toDomain(PedidoEntity entity) {
        return Pedido.builder()
                .id(entity.getId())
                .numeroPedido(entity.getNumeroPedido())
                .dataPedido(entity.getDataPedido())
                .status(entity.getStatus())
                .valorTotal(entity.getValorTotal())
                .valorFrete(entity.getValorFrete())
                .desconto(entity.getDesconto())
                .observacoes(entity.getObservacoes())
                .usuario(userMapper.toDomain(entity.getUsuario()))
                .itens(entity.getItens().stream()
                        .map(itemMapper::toDomain)
                        .collect(Collectors.toSet()))
                .pagamento(pagamentoMapper.toDomain(entity.getPagamento()))
                .build();
    }

    public PedidoEntity toEntity(Pedido pedido) {
        if (pedido == null) return null;

        UsuarioEntity usuarioEntity = null;
        if (pedido.getUsuario() != null && pedido.getUsuario().getId() != null) {
            usuarioEntity = UsuarioEntity.builder()
                    .id(pedido.getUsuario().getId()) // Integer
                    .build();
        }

        return PedidoEntity.builder()
                .id(pedido.getId())
                .numeroPedido(pedido.getNumeroPedido())
                .dataPedido(pedido.getDataPedido())
                .status(pedido.getStatus())
                .valorTotal(pedido.getValorTotal())
                .valorFrete(pedido.getValorFrete())
                .desconto(pedido.getDesconto())
                .observacoes(pedido.getObservacoes())
                .usuario(usuarioEntity)
                .build();
    }
}

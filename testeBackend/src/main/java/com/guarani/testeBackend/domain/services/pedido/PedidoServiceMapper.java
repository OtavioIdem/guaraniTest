package com.guarani.testeBackend.domain.services.pedido;

import com.guarani.testeBackend.application.dto.PedidoRequestDTO;
import com.guarani.testeBackend.application.dto.PedidoResponseDTO;
import com.guarani.testeBackend.domain.entities.ItemPedido;
import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.entities.Usuario;

import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class PedidoServiceMapper {
    public Pedido mapToDomain(PedidoRequestDTO dto) {
        Set<ItemPedido> itens = dto.itens()
                .stream()
                .map(i -> new ItemPedido(
                        null,
                        i.quantidade(),
                        i.precoUnitario(),
                        null,
                        i.produtoId(),
                        null
                  )
                )
                .collect(Collectors.toSet());

        Usuario usuario = Usuario.builder()
                .id(dto.usuarioId())
                .build();

        return new Pedido(
                null,
                dto.numeroPedido(),
                dto.dataPedido(),
                dto.status(),
                null, // valorTotal será calculado
                dto.valorFrete(),
                dto.desconto(),
                dto.observacoes(),
                usuario,
                itens,
                null
        );
    }

    public PedidoResponseDTO mapToResponse(Pedido pedido) {
        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getNumeroPedido(),
                pedido.getDataPedido(),
                pedido.getStatus(),
                pedido.getValorTotal(),
                pedido.getValorFrete(),
                pedido.getDesconto(),
                pedido.getObservacoes()
        );
    }
}

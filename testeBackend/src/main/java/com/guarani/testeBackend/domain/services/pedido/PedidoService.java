package com.guarani.testeBackend.domain.services.pedido;

import com.guarani.testeBackend.application.dto.PedidoFiltroDTO;
import com.guarani.testeBackend.application.dto.PedidoRequestDTO;
import com.guarani.testeBackend.application.dto.PedidoResponseDTO;
import com.guarani.testeBackend.application.enums.EStatusPedido;
import com.guarani.testeBackend.application.usecase.pedido.*;
import com.guarani.testeBackend.domain.entities.Pedido;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final CriarPedidoUseCase criarPedido;
    private final AtualizarPedidoUseCase atualizarPedido;
    private final DeletarPedidoUseCase deletarPedido;
    private final BuscarPedidoPorIdUseCase buscarPedidoPorId;
    private final RecalcularPedidoUseCase recalcularPedido;
    private final ListarPedidoUseCase listarPedido;
    private final PedidoServiceMapper mapper;


    public PedidoResponseDTO criarPedido(PedidoRequestDTO data) {
        Pedido pedido = mapper.mapToDomain(data);
        return mapper.mapToResponse(criarPedido.exeucte(pedido));
    }

    public PedidoResponseDTO atualizarPedido(Long id, PedidoRequestDTO data) {
        Pedido pedido = mapper.mapToDomain(data);
        return mapper.mapToResponse(atualizarPedido.execute(id, pedido));
    }

    public PedidoResponseDTO buscarPorId(Long id) {
        return mapper.mapToResponse(buscarPedidoPorId.execute(id));
    }

    public void deletarPedido(Long id) {
        deletarPedido.execute(id);
    }

    public PedidoResponseDTO recalcularPedido(Long id) {
        return mapper.mapToResponse(recalcularPedido.execute(id));
    }

    public List<PedidoResponseDTO> listarPedido(
            EStatusPedido status,
            LocalDateTime dataInicio,
            LocalDateTime dataFim,
            BigDecimal valorMin,
            BigDecimal valorMax
    ) {
        PedidoFiltroDTO filtro = new PedidoFiltroDTO(
                status,
                dataInicio,
                dataFim,
                valorMin,
                valorMax
        );

        return listarPedido.execute(filtro)
                .stream()
                .map(
                        p -> new PedidoResponseDTO(
                                p.getId(),
                                p.getNumeroPedido(),
                                p.getDataPedido(),
                                p.getStatus(),
                                p.getValorTotal(),
                                p.getValorFrete(),
                                p.getDesconto(),
                                p.getObservacoes()
                        )
                )
                .collect(Collectors.toList());
    }

}

package com.guarani.testeBackend.application.usecase.pedido;

import com.guarani.testeBackend.application.dto.PedidoFiltroDTO;
import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarPedidoUseCase {
    private final IPedidoRepository repository;

    public List<Pedido> execute(PedidoFiltroDTO filtro){
        return repository.findAll()
                .stream()
                .filter(p -> filtro.status() == null || p.getStatus() == filtro.status())
                .filter(p -> filtro.dataInicio() == null || !p.getDataPedido().isBefore(filtro.dataInicio()))
                .filter(p -> filtro.dataFim() == null || !p.getDataPedido().isAfter(filtro.dataFim()))
                .filter(p -> filtro.valorMin() == null || p.getValorTotal().compareTo(filtro.valorMin()) >= 0)
                .filter(p -> filtro.valorMax() == null || p.getValorTotal().compareTo(filtro.valorMax()) <= 0)
                .toList();
    }
}

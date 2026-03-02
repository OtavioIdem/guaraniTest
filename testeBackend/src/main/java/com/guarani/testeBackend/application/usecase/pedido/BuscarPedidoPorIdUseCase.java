package com.guarani.testeBackend.application.usecase.pedido;

import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuscarPedidoPorIdUseCase {
    private final IPedidoRepository repository;

    public Pedido execute(Long id) {
        return repository.findById(id)
                .orElseThrow( () -> new RuntimeException("Nenhum pedido encontrado") );
    }
}

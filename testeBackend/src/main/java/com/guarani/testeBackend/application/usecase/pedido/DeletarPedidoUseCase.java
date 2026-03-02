package com.guarani.testeBackend.application.usecase.pedido;

import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeletarPedidoUseCase {
    private final IPedidoRepository repository;

    public void execute(Long id) {
        if(repository.findById(id).isEmpty())
            throw new RuntimeException("Nenhum pedido encontrado");

        repository.delete(id);
    }

}

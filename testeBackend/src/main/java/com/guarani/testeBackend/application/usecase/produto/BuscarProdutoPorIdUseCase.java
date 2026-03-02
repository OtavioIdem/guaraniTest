package com.guarani.testeBackend.application.usecase.produto;

import com.guarani.testeBackend.domain.entities.Produto;
import com.guarani.testeBackend.domain.ports.IProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuscarProdutoPorIdUseCase {
    private final IProdutoRepository repository;

    public Produto execute(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }
}

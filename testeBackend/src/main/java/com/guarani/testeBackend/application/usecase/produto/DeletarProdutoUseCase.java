package com.guarani.testeBackend.application.usecase.produto;

import com.guarani.testeBackend.domain.ports.IProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeletarProdutoUseCase {
    private final IProdutoRepository repository;

    public void execute(Long id) {
        if(repository.findById(id).isEmpty())
            throw new RuntimeException("Produto não encontrado");

        repository.deleteById(id);
    }
}

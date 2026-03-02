package com.guarani.testeBackend.application.usecase.produto;

import com.guarani.testeBackend.domain.entities.Produto;
import com.guarani.testeBackend.domain.ports.IProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AtualizarProdutoUseCase {
    private final IProdutoRepository repository;

    public Produto execute(Long id, Produto produtoAtualizado) {
        Produto existente = repository.findById(id)
                .orElseThrow( () -> new RuntimeException("Produto não encontrado") );

        existente.setNome(produtoAtualizado.getNome());
        existente.setPreco(produtoAtualizado.getPreco());
        existente.setCategoriaId(produtoAtualizado.getCategoriaId());

        return repository.save(existente);
    }
}

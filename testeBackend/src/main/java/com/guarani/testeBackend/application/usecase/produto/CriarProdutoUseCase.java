package com.guarani.testeBackend.application.usecase.produto;

import com.guarani.testeBackend.domain.entities.Produto;
import com.guarani.testeBackend.domain.ports.ICategoriaRepository;
import com.guarani.testeBackend.domain.ports.IProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CriarProdutoUseCase {
    private final IProdutoRepository repository;
    private final ICategoriaRepository categoriaRepository;

    public Produto execute(Produto produto) {
        produto.setDataCadastro(LocalDateTime.now());

        return repository.save(produto);
    }
}

package com.guarani.testeBackend.application.usecase.produto;

import com.guarani.testeBackend.application.dto.ProdutoFiltroDTO;
import com.guarani.testeBackend.domain.entities.Produto;
import com.guarani.testeBackend.domain.ports.IProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BuscarProdutoUseCase {
    private final IProdutoRepository repository;

    public List<Produto> execute(ProdutoFiltroDTO filtro) {
        if(filtro.nome() != null && filtro.nome().isBlank() && filtro.precoMax() != null && filtro.precoMin() != null) {

            return repository.findByNomeContainingIgnoreCase(filtro.nome())
                    .stream()
                    .filter(p -> p.getPreco().compareTo(filtro.precoMin()) >= 0 &&
                            p.getPreco().compareTo(filtro.precoMax()) <= 0)
                    .toList();
        }

        if(filtro.nome() != null && !filtro.nome().isBlank()) {
            return repository.findByNomeContainingIgnoreCase(filtro.nome());
        }

        if(filtro.precoMax() != null && filtro.precoMin() != null) {
            return repository.findByPrecoBetween(filtro.precoMin(), filtro.precoMax());
        }

        return repository.findAll();
    }

}

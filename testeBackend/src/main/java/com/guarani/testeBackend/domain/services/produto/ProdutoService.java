package com.guarani.testeBackend.domain.services.produto;

import com.guarani.testeBackend.application.dto.ProdutoFiltroDTO;
import com.guarani.testeBackend.application.dto.ProdutoRequestDTO;
import com.guarani.testeBackend.application.dto.ProdutoResponseDTO;
import com.guarani.testeBackend.application.usecase.produto.*;
import com.guarani.testeBackend.domain.entities.Categoria;
import com.guarani.testeBackend.domain.entities.Produto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    private final BuscarProdutoUseCase buscarProdutoUseCase;
    private final AtualizarProdutoUseCase atualizarProdutoUseCase;
    private final BuscarProdutoPorIdUseCase buscarProdutoPorIdUseCase;
    private final CriarProdutoUseCase criarProdutoUseCase;
    private final DeletarProdutoUseCase deletarProdutoUseCase;

    public List<ProdutoResponseDTO> buscarComFiltro(ProdutoFiltroDTO filtro) {
        return buscarProdutoUseCase.execute(filtro)
                .stream()
                .map(produto -> new ProdutoResponseDTO(
                        produto.getId(),
                        produto.getNome(),
                        produto.getPreco(),
                        produto.getCategoriaId(),
                        produto.getDataCadastro()
                ))
                .toList();
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO data) {
        Produto produto = new Produto(
                null,
                data.nome(),
                data.descricao(),
                data.preco(),
                data.status(),
                LocalDateTime.now(),
                data.categoriaId(),
                null
        );

        Produto salvo = criarProdutoUseCase.execute(produto);
        return mapToResponse(salvo);
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO data) {
        Produto produto = new Produto(
                id,
                data.nome(),
                data.descricao(),
                data.preco(),
                data.status(),
                LocalDateTime.now(),
                data.categoriaId(),
                null
        );

        return mapToResponse(atualizarProdutoUseCase.execute(id, produto));
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        return mapToResponse(buscarProdutoPorIdUseCase.execute(id));
    }

    public void deletar(Long id){
        deletarProdutoUseCase.execute(id);
    }

    private ProdutoResponseDTO mapToResponse(Produto produto) {
        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getCategoriaId(),
                produto.getDataCadastro()
        );
    }

}

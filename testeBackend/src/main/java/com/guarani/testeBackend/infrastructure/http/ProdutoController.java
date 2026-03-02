package com.guarani.testeBackend.infrastructure.http;

import com.guarani.testeBackend.application.dto.ProdutoFiltroDTO;
import com.guarani.testeBackend.application.dto.ProdutoRequestDTO;
import com.guarani.testeBackend.application.dto.ProdutoResponseDTO;
import com.guarani.testeBackend.domain.services.produto.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;


@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;


    /**
     * GET /produtos
     * GET /produtos?nome=notebook
     * GET /produtos?precoMin=1000&precoMax=5000
     * GET /produtos?nome=note&precoMin=1000&precoMax=5000
     * */
    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> buscar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false)BigDecimal precoMin,
            @RequestParam(required = false)BigDecimal precoMax
    ) {
        ProdutoFiltroDTO filtro = new ProdutoFiltroDTO(nome, precoMin, precoMax);

        return ResponseEntity.ok(produtoService.buscarComFiltro(filtro));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProdutoResponseDTO> criar(@RequestBody ProdutoRequestDTO body){
        return ResponseEntity.ok(produtoService.criar(body));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProdutoResponseDTO> atualizar(@RequestBody ProdutoRequestDTO body, @PathVariable Long id){
        return ResponseEntity.ok(produtoService.atualizar(id, body));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProdutoResponseDTO> deletar(@PathVariable Long id){
        produtoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}

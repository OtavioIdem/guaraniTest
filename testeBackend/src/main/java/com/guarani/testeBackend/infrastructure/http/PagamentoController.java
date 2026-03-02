package com.guarani.testeBackend.infrastructure.http;

import com.guarani.testeBackend.application.dto.PagamentoRequestDTO;
import com.guarani.testeBackend.application.dto.PagamentoResponseDTO;
import com.guarani.testeBackend.application.enums.EStatusPagamento;
import com.guarani.testeBackend.domain.services.pagamento.PagamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pagamento")
@RequiredArgsConstructor
public class PagamentoController {
    private final PagamentoService pagamentoService;

    @PostMapping
    public ResponseEntity<PagamentoResponseDTO> registrarPagamento(@RequestBody PagamentoRequestDTO body) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pagamentoService.registrar(body));
    }


    //PATCH /pagamentos/123/status?status=PAGO
    @PatchMapping("/{id}/status")
    public ResponseEntity<PagamentoResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @RequestParam EStatusPagamento status
    ){
        return ResponseEntity.ok(pagamentoService.atualizar(id, status));
    }
}

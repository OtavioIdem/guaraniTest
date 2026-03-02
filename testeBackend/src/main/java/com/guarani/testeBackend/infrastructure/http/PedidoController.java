package com.guarani.testeBackend.infrastructure.http;

import com.guarani.testeBackend.application.dto.PedidoRequestDTO;
import com.guarani.testeBackend.application.dto.PedidoResponseDTO;
import com.guarani.testeBackend.application.enums.EStatusPedido;
import com.guarani.testeBackend.domain.services.pedido.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping("/{id}/recalcular")
    public ResponseEntity<PedidoResponseDTO> recalcularPedido(@PathVariable Long id){
        return ResponseEntity.ok(pedidoService.recalcularPedido(id));
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> criar(@RequestBody PedidoRequestDTO body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.criarPedido(body));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> atualizar(@PathVariable Long id, @RequestBody PedidoRequestDTO body) {
        return ResponseEntity.ok(pedidoService.atualizarPedido(id, body));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PedidoResponseDTO> deletar(@PathVariable Long id) {
        pedidoService.deletarPedido(id);
        return ResponseEntity.noContent().build();
    }


    //GET /pedidos?status=CONCLUIDO&dataInicio=2026-01-01T00:00:00&valorMax=500
    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> listar(
            @RequestParam(required = false) EStatusPedido status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFim,
            @RequestParam(required = false) BigDecimal valorMin,
            @RequestParam(required = false) BigDecimal valorMax
    ) {
        return ResponseEntity.ok(pedidoService.listarPedido(status, dataInicio, dataFim, valorMin, valorMax));
    }

}

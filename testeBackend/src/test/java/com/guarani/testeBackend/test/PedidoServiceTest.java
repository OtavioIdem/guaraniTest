package com.guarani.testeBackend.test;

import com.guarani.testeBackend.application.dto.PedidoRequestDTO;
import com.guarani.testeBackend.application.dto.PedidoResponseDTO;
import com.guarani.testeBackend.application.enums.EStatusPedido;
import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.entities.Usuario;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import com.guarani.testeBackend.domain.services.pedido.PedidoService;
import com.guarani.testeBackend.domain.services.pedido.PedidoServiceMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PedidoServiceTest {
    private final PedidoServiceMapper mapper = new PedidoServiceMapper();

    @Mock
    private IPedidoRepository pedidoRepository;

    @InjectMocks
    private PedidoService pedidoService;

    @Test
    void deveCriarPedido(){
        PedidoRequestDTO pedido = new PedidoRequestDTO(
                1L,
                LocalDateTime.now(),
                EStatusPedido.PENDENTE,
                BigDecimal.valueOf(25),
                BigDecimal.valueOf(100),
                "Produto frágil",
                1,
                null
        );


        when(pedidoRepository.save(any())).thenReturn(mapper.mapToDomain(pedido));

        PedidoResponseDTO resultado = pedidoService.criarPedido(pedido);

        assertNotNull(resultado);
        assertEquals(BigDecimal.valueOf(100), resultado.valorTotal());
        assertEquals(EStatusPedido.PENDENTE, resultado.status());
    }

}

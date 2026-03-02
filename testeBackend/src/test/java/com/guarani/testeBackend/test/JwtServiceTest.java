package com.guarani.testeBackend.test;

import com.guarani.testeBackend.domain.entities.Usuario;
import com.guarani.testeBackend.infrastructure.config.jwt.JwtService;
import org.junit.jupiter.api.Test;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class JwtServiceTest {
    private JwtService jwtService = new JwtService();

    @Test
    void deveGerarToken() {
        Usuario usuario = new Usuario();
        usuario.setId(1);
        usuario.setNome("Guarani");
        usuario.setPerfilId(1L);

        String token = jwtService.gerarToken(usuario);

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

}

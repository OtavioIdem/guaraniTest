package com.guarani.testeBackend.infrastructure.config.Oauth;

import com.guarani.testeBackend.domain.entities.Usuario;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OAuthService {

    public String gerarToken(Usuario usuario) {
        return "oauth-" + UUID.randomUUID().toString();
    }

    public Long getValidate(String token) {
        return System.currentTimeMillis() + 1000 + 3600;
    }
}

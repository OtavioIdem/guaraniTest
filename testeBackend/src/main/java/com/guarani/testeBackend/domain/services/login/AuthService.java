package com.guarani.testeBackend.domain.services.login;

import com.guarani.testeBackend.application.dto.AuthResponse;
import com.guarani.testeBackend.application.dto.LoginRequest;
import com.guarani.testeBackend.application.usecase.login.ValidarUsuarioUseCase;
import com.guarani.testeBackend.domain.entities.Usuario;
import com.guarani.testeBackend.infrastructure.config.Oauth.OAuthService;
import com.guarani.testeBackend.infrastructure.config.jwt.JwtService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final JwtService jwtAuthService;
    private final OAuthService oAuthService;
    private final ValidarUsuarioUseCase validarUsuarioUseCase;

    public AuthService(
            JwtService jwtAuthService,
            OAuthService oauthAuthService,
            ValidarUsuarioUseCase validarUsuarioUseCase
    ){
        this.jwtAuthService = jwtAuthService;
        this.oAuthService = oauthAuthService;
        this.validarUsuarioUseCase = validarUsuarioUseCase;
    }

    public AuthResponse autenticar(LoginRequest request) {
        Usuario usuario = validarUsuarioUseCase.execute(request.username(), request.password());

        if("OAUTH".equalsIgnoreCase(request.tipoAutenticacao())){
            String token = oAuthService.gerarToken(usuario);
            return toController(token, "OAUTH", oAuthService.getValidate(token));
        }

        //Jwt definido como default
        String token = jwtAuthService.gerarToken(usuario);
        return toController(token, "JWT", jwtAuthService.getValidate(token));

    }

    private AuthResponse toController(String token, String tipo, Long Validade) {
        return new AuthResponse(
                token,
                tipo,
                Validade
        );
    }

}

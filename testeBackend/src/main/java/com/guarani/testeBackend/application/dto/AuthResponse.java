package com.guarani.testeBackend.application.dto;

public record AuthResponse(
        String token,
        String tipo,    //jwt ou OAuth
        Long validade
) { }

package com.guarani.testeBackend.application.dto;

public record LoginRequest(
        String username,    //email
        String password,
        String tipoAutenticacao //Jwt ou OAuth
) { }

package com.guarani.testeBackend.infrastructure.http;


import com.guarani.testeBackend.application.dto.AuthResponse;
import com.guarani.testeBackend.application.dto.LoginRequest;
import com.guarani.testeBackend.domain.services.login.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(
            AuthService authService
    ){
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = authService.autenticar(request);
        return ResponseEntity.ok(response);
    }
}

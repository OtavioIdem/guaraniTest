package com.guarani.testeBackend.application.usecase.login;

import com.guarani.testeBackend.domain.entities.Usuario;
import com.guarani.testeBackend.domain.ports.IUsuarioRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidarUsuarioUseCase {
    private final IUsuarioRepository usuarioRepository;

    public ValidarUsuarioUseCase(
            IUsuarioRepository usuarioRepository
    ) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario execute(String username, String password) {
        Usuario entity = usuarioRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if(password.equals(entity.getSenha()) )
            throw new RuntimeException("Senha Inválida!");

        return entity;
    }
}

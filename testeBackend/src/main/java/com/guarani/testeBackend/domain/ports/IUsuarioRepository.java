package com.guarani.testeBackend.domain.ports;

import com.guarani.testeBackend.domain.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface IUsuarioRepository {
    List<Usuario> findAll();
    Optional<Usuario> findById(Integer id);
    Optional<Usuario> findByEmail(String email);
    Usuario save(Usuario usuario);
    Usuario update(Usuario usuario);
    void delete(Integer id);
}

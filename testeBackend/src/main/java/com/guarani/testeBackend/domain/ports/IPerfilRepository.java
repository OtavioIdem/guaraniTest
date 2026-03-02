package com.guarani.testeBackend.domain.ports;

import com.guarani.testeBackend.domain.entities.Perfil;

import java.util.List;
import java.util.Optional;

public interface IPerfilRepository {
    List<Perfil> findAll();
    Optional<Perfil> findById(Long id);
    Perfil save(Perfil perfil);
    Perfil update(Perfil perfil);
    void delete(Long id);
}

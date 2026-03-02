package com.guarani.testeBackend.domain.ports;

import com.guarani.testeBackend.domain.entities.Categoria;
import com.guarani.testeBackend.infrastructure.persistence.jpa.CategoriaEntity;

import java.util.List;
import java.util.Optional;

public interface ICategoriaRepository {
    List<Categoria> findALl();
    Optional<Categoria> findById(Long id);
    Categoria save(Categoria categoria);
    Categoria update(Categoria categoria);
    void delete(Categoria categoria);
}

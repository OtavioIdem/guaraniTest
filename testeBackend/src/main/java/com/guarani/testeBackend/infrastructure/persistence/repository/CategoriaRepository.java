package com.guarani.testeBackend.infrastructure.persistence.repository;

import com.guarani.testeBackend.infrastructure.persistence.jpa.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<CategoriaEntity, Long> {
}

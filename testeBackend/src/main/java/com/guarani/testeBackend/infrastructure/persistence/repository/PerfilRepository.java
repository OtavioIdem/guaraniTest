package com.guarani.testeBackend.infrastructure.persistence.repository;

import com.guarani.testeBackend.infrastructure.persistence.jpa.PerfilEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilRepository extends JpaRepository<PerfilEntity, Long> {

}

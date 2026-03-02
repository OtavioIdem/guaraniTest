package com.guarani.testeBackend.infrastructure.persistence.adapters.mappers;

import com.guarani.testeBackend.domain.entities.Perfil;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PerfilEntity;
import org.springframework.stereotype.Component;

@Component
public class PerfilMapper {
    public Perfil toDomain(PerfilEntity entity) {
        return new Perfil(
                entity.getId(),
                entity.getDescricao(),
                entity.isStatus()
        );
    }

    public PerfilEntity toEntity(Perfil perfil) {
        PerfilEntity entity = new PerfilEntity();

        entity.setId(perfil.getId());
        entity.setDescricao(perfil.getDescricao());
        entity.setStatus(perfil.isStatus());

        return entity;
    }
}

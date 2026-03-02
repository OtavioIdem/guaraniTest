package com.guarani.testeBackend.infrastructure.persistence.adapters.mappers;

import com.guarani.testeBackend.domain.entities.Categoria;
import com.guarani.testeBackend.infrastructure.persistence.jpa.CategoriaEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {
    public Categoria toDomain(CategoriaEntity entity) {
        return new Categoria(
                entity.getId(),
                entity.getDescricao()
        );
    }

    public CategoriaEntity toEntity(Categoria categoria) {
        CategoriaEntity entity = new CategoriaEntity();

        entity.setId(categoria.getId());
        entity.setDescricao(categoria.getDescricao());

        return entity;
    }
}

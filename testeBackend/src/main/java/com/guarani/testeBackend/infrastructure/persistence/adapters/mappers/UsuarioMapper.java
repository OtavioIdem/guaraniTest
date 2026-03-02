package com.guarani.testeBackend.infrastructure.persistence.adapters.mappers;

import com.guarani.testeBackend.domain.entities.Usuario;
import com.guarani.testeBackend.infrastructure.persistence.jpa.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {
    public Usuario toDomain(UsuarioEntity entity) {
        return new Usuario(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getSenha(),
                entity.isStatus(),
                entity.getTentativasLogin(),
                entity.getUltimoLogin(),
                entity.getDataCriacao(),
                entity.getDataAtualizacao(),
                null //entity.getPerfis(PerfilEntity.builder().build())
        );
    }

    public UsuarioEntity toEntity(Usuario domain) {
        UsuarioEntity entity = new UsuarioEntity();

        entity.setId(domain.getId());
        entity.setNome(domain.getNome());
        entity.setEmail(domain.getEmail());
        entity.setSenha(domain.getSenha());
        entity.setTentativasLogin(domain.getTentativasLogin());
        entity.setUltimoLogin(domain.getUltimoLogin());
        entity.setDataCriacao(domain.getDataCriacao());
        entity.setDataAtualizacao(domain.getDataAtualizacao());

        return entity;
    }
}

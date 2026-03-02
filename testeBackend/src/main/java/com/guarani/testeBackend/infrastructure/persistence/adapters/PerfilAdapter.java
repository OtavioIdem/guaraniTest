package com.guarani.testeBackend.infrastructure.persistence.adapters;

import com.guarani.testeBackend.domain.entities.Perfil;
import com.guarani.testeBackend.domain.ports.IPerfilRepository;
import com.guarani.testeBackend.infrastructure.persistence.adapters.mappers.PerfilMapper;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PerfilEntity;
import com.guarani.testeBackend.infrastructure.persistence.repository.PerfilRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PerfilAdapter implements IPerfilRepository {
    private final PerfilRepository repository;
    private final PerfilMapper mapper;

    @Override
    public List<Perfil> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Perfil> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Perfil save(Perfil perfil) {
        PerfilEntity entity = repository.save(mapper.toEntity(perfil));
        return mapper.toDomain(entity);
    }

    @Override
    public Perfil update(Perfil perfil) {
        PerfilEntity entity = repository.save(mapper.toEntity(perfil));
        return mapper.toDomain(entity);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}

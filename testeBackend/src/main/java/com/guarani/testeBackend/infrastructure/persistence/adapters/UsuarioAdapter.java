package com.guarani.testeBackend.infrastructure.persistence.adapters;

import com.guarani.testeBackend.domain.entities.Usuario;
import com.guarani.testeBackend.domain.ports.IUsuarioRepository;
import com.guarani.testeBackend.infrastructure.persistence.adapters.mappers.UsuarioMapper;
import com.guarani.testeBackend.infrastructure.persistence.jpa.UsuarioEntity;
import com.guarani.testeBackend.infrastructure.persistence.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UsuarioAdapter implements IUsuarioRepository {
    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    @Override
    public List<Usuario> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Usuario> findById(Integer id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(mapper::toDomain);
    }

    @Override
    public Usuario save(Usuario usuario) {
        UsuarioEntity entity = repository.save(mapper.toEntity(usuario));

        return mapper.toDomain(entity);
    }

    @Override
    public Usuario update(Usuario usuario) {
        UsuarioEntity entity = repository.save(mapper.toEntity(usuario));

        return mapper.toDomain(entity);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

}

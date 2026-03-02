package com.guarani.testeBackend.infrastructure.persistence.adapters;

import com.guarani.testeBackend.domain.entities.Categoria;
import com.guarani.testeBackend.domain.ports.ICategoriaRepository;
import com.guarani.testeBackend.infrastructure.persistence.adapters.mappers.CategoriaMapper;
import com.guarani.testeBackend.infrastructure.persistence.jpa.CategoriaEntity;
import com.guarani.testeBackend.infrastructure.persistence.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CategoriaAdapter implements ICategoriaRepository {
    private final CategoriaRepository repository;
    private final CategoriaMapper mapper;

    @Override
    public List<Categoria> findALl() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Categoria> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Categoria save(Categoria categoria) {
        CategoriaEntity repo = repository.save(mapper.toEntity(categoria));
        return mapper.toDomain(repo);
    }

    @Override
    public Categoria update(Categoria categoria) {
        CategoriaEntity updateData = repository.findById(categoria.getId())
                .orElseThrow(() -> new RuntimeException("Categoria desconhecida!"));

        updateData.setDescricao(categoria.getDescricao());

        CategoriaEntity repo = repository.save(updateData);

        return mapper.toDomain(repo);
    }

    @Override
    public void delete(Categoria categoria) {
        repository.deleteById(categoria.getId());
    }
}

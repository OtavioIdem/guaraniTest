package com.guarani.testeBackend.infrastructure.persistence.adapters;

import com.guarani.testeBackend.application.enums.EStatusPedido;
import com.guarani.testeBackend.domain.entities.Pedido;
import com.guarani.testeBackend.domain.ports.IPedidoRepository;
import com.guarani.testeBackend.infrastructure.persistence.adapters.mappers.PedidoMapper;
import com.guarani.testeBackend.infrastructure.persistence.jpa.PedidoEntity;
import com.guarani.testeBackend.infrastructure.persistence.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PedidoAdapter implements IPedidoRepository {
    private final PedidoRepository repository;
    private final PedidoMapper mapper;

    @Override
    public List<Pedido> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Pedido> findById(long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Pedido save(Pedido pedido) {
        PedidoEntity entity = repository.save(mapper.toEntity(pedido));
        return mapper.toDomain(entity);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Pedido update(Pedido pedido) {
        PedidoEntity entity = repository.save(mapper.toEntity(pedido));
        return mapper.toDomain(entity);
    }

    @Override
    public List<Pedido> findByStatus(EStatusPedido status) {
        return repository.findByStatus(status)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Pedido> findByUsuario(Long usuarioId) {
        return repository.findByUsuario_Id(usuarioId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Pedido> findByDataPedido(LocalDateTime dataPedido) {
        return repository.findByDataPedido(dataPedido)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}

package com.example.backend.backend.service;

import com.example.backend.backend.model.Boleta;
import com.example.backend.backend.repository.BoletaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BoletaService {
    private final BoletaRepository repository;

    public List<Boleta> findAll() {
        return repository.findAll();
    }

    public List<Boleta> findByUsuarioId(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }

    public Optional<Boleta> findById(Long id) {
        return repository.findById(id);
    }

    public Boleta save(Boleta boleta) {
        return repository.save(boleta);
    }
}

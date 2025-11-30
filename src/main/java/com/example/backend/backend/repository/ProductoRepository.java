package com.example.backend.backend.repository;

import com.example.backend.backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    java.util.Optional<Producto> findByNombre(String nombre);
}

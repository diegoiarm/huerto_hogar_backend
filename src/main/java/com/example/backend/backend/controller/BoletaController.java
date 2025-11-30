package com.example.backend.backend.controller;

import com.example.backend.backend.model.Boleta;
import com.example.backend.backend.model.Usuario;
import com.example.backend.backend.service.BoletaService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/boletas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BoletaController {

    private final BoletaService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('CLIENTE', 'VENDEDOR', 'ADMIN')")
    public List<Boleta> getAll() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // Si es ADMIN o VENDEDOR, ve todo
        if (auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN") || a.getAuthority().equals("ROLE_VENDEDOR"))) {
            return service.findAll();
        }

        // Si es CLIENTE, solo ve las suyas
        Usuario usuario = (Usuario) auth.getPrincipal();
        return service.findByUsuarioId(usuario.getId());
    }

    @PostMapping
    @PreAuthorize("hasRole('CLIENTE')")
    public Boleta create(@RequestBody Boleta boleta) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = (Usuario) auth.getPrincipal();

        boleta.setUsuario(usuario);
        boleta.setFecha(LocalDateTime.now());

        if (boleta.getDetalles() != null) {
            boleta.getDetalles().forEach(detalle -> detalle.setBoleta(boleta));
        }

        return service.save(boleta);
    }
}

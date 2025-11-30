package com.example.backend.backend.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.backend.model.Usuario;
import com.example.backend.backend.repository.UsuarioRepository;
import com.example.backend.backend.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private org.springframework.security.crypto.password.PasswordEncoder passwordEncoder;

    @GetMapping("/me")
    @org.springframework.security.access.prepost.PreAuthorize("isAuthenticated()")
    public Usuario getMyProfile() {
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder
                .getContext().getAuthentication();
        return (Usuario) auth.getPrincipal();
    }

    @GetMapping("/all")
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    public List<Usuario> getAllUsuario() {
        return usuarioService.getAllUsuarios();
    }

    @PostMapping("/save")
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    public Usuario postUsuario(@RequestBody Usuario entity) {
        entity.setPassword(passwordEncoder.encode(entity.getPassword()));
        return usuarioService.saveUsuario(entity);
    }

    @GetMapping("/find/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    public Optional<Usuario> getUsuarioId(@PathVariable Long id) {
        return usuarioService.findByIdUsuario(id);
    }

    @DeleteMapping("/delete/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    public void deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuario(id);
    }

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PutMapping("/update/{id}")
    @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
    public Optional<Object> putUsuario(@PathVariable Long id, @RequestBody Usuario entity) {

        return usuarioRepository.findById(id)
                .map(existeUsuario -> {
                    existeUsuario.setNombreCompleto(entity.getNombreCompleto());
                    // Solo actualizar password si viene algo, y codificarla
                    if (entity.getPassword() != null && !entity.getPassword().isEmpty()) {
                        existeUsuario.setPassword(passwordEncoder.encode(entity.getPassword()));
                    }
                    existeUsuario.setRut(entity.getRut());
                    existeUsuario.setEmail(entity.getEmail());
                    existeUsuario.setTelefono(entity.getTelefono());
                    existeUsuario.setRegion(entity.getRegion());
                    existeUsuario.setComuna(entity.getComuna());
                    existeUsuario.setRole(entity.getRole()); // Permitir actualizar rol
                    Usuario usuarioUpdate = usuarioRepository.save(existeUsuario);
                    return usuarioUpdate;
                });
    }

}

package com.example.backend.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.backend.model.Usuario;
import com.example.backend.backend.repository.UsuarioRepository;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> getAllUsuarios(){
        return usuarioRepository.findAll();
    }
    public Usuario saveUsuario(Usuario user){
        user.setId(null);
        return usuarioRepository.save(user);
    }
    public Optional<Usuario> findByIdUsuario(Long id){
        return usuarioRepository.findById(id);
    }
    public void deleteUsuario(Long id){
        usuarioRepository.deleteById(id);
    }
}
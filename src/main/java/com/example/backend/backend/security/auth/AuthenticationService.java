package com.example.backend.backend.security.auth;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.backend.backend.model.Usuario;
import com.example.backend.backend.repository.UsuarioRepository;
import com.example.backend.backend.security.jwt.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
        private final UsuarioRepository repository;
        private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;

        private final AuthenticationManager authenticationManager;

        // Método para manejar el registro de usuarios
        public AuthenticationResponse register(RegisterRequest request) {
                var usuario = Usuario.builder()
                                .nombreCompleto(request.getNombreCompleto())
                                .email(request.getEmail())
                                .password(passwordEncoder.encode(request.getPassword()))
                                .rut(request.getRut())
                                .region(request.getRegion())
                                .comuna(request.getComuna())
                                .telefono(request.getTelefono())
                                .role(com.example.backend.backend.model.Role.CLIENTE) // Asigna rol por defecto
                                .build();
                repository.save(usuario);
                var jwtToken = jwtService.generateToken(usuario);
                return AuthenticationResponse.builder()
                                .token(jwtToken)
                                .build();
        }

        public AuthenticationResponse authenticate(AuthenticationRequest request) {
                authenticationManager.authenticate(
                                new UsernamePasswordAuthenticationToken(
                                                request.getEmail(),
                                                request.getPassword()));
                var usuario = repository.findByEmail(request.getEmail())
                                .orElseThrow();
                var jwtToken = jwtService.generateToken(usuario);
                return AuthenticationResponse.builder()
                                .token(jwtToken)
                                .build();
        }
}

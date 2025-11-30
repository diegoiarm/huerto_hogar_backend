package com.example.backend.backend.security.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class RegisterRequest {
    private String nombreCompleto;
    private String email;
    private String password;
    private String rut;
    private String region;
    private String comuna;
    private String telefono;
}

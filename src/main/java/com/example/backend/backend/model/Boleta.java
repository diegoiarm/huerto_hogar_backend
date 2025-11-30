package com.example.backend.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Boleta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private String nombreCompleto;
    private String telefono;
    private String direccionCompleta;
    private String comuna;
    private String region;
    private String codigoPostal;

    private String tipoEntrega;
    private String notas;

    private java.math.BigDecimal subtotal;
    private java.math.BigDecimal descuento;
    private java.math.BigDecimal iva;
    private java.math.BigDecimal total;

    private LocalDateTime fecha;

    @OneToMany(mappedBy = "boleta", cascade = CascadeType.ALL)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private List<DetalleBoleta> detalles;
}

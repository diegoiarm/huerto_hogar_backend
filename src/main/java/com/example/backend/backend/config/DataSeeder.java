// Esta clase fue creada para inicializar datos de prueba en la base de datos al iniciar el backend
// (Crea un usuario ADMIN y un usuario CLIENTE con datos definidos con anterioridad)

package com.example.backend.backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.backend.backend.model.Role;
import com.example.backend.backend.model.Usuario;
import com.example.backend.backend.repository.UsuarioRepository;

@Configuration
public class DataSeeder {

        @Bean
        CommandLineRunner initDatabase(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
                return args -> {
                        // Crear usuario ADMIN (Juanito)
                        if (usuarioRepository.findByEmail("juanito@duoc.cl").isEmpty()) {
                                Usuario admin = Usuario.builder()
                                                .nombreCompleto("Juanito Admin")
                                                .email("juanito@duoc.cl")
                                                .password(passwordEncoder.encode("1234"))
                                                .rut("12.345.678-9")
                                                .telefono("+56912345678")
                                                .region("Región Metropolitana de Santiago")
                                                .comuna("Santiago")
                                                .role(Role.ADMIN)
                                                .build();
                                usuarioRepository.save(admin);
                                System.out.println("Usuario ADMIN creado: juanito@duoc.cl / 1234");
                        }

                        // Crear usuario CLIENTE (Maria)
                        if (usuarioRepository.findByEmail("maria@duoc.cl").isEmpty()) {
                                Usuario user = Usuario.builder()
                                                .nombreCompleto("Maria User")
                                                .email("maria@duoc.cl")
                                                .password(passwordEncoder.encode("abcd"))
                                                .rut("98.765.432-1")
                                                .telefono("+56987654321")
                                                .region("Región de Valparaíso")
                                                .comuna("Viña del Mar")
                                                .role(Role.CLIENTE)
                                                .build();
                                usuarioRepository.save(user);
                                System.out.println("Usuario CLIENTE creado: maria@duoc.cl / abcd");
                        }

                        // Crear usuario VENDEDOR (Pedro)
                        if (usuarioRepository.findByEmail("vendedor@duoc.cl").isEmpty()) {
                                Usuario vendedor = Usuario.builder()
                                                .nombreCompleto("Pedro Vendedor")
                                                .email("vendedor@duoc.cl")
                                                .password(passwordEncoder.encode("vendedor123"))
                                                .rut("11.222.333-4")
                                                .telefono("+56911223344")
                                                .region("Región del Biobío")
                                                .comuna("Concepción")
                                                .role(Role.VENDEDOR)
                                                .build();
                                usuarioRepository.save(vendedor);
                                System.out.println("Usuario VENDEDOR creado: vendedor@duoc.cl / vendedor123");
                        }

                        // --- SEED CATEGORIAS ---
                        seedCategoriasAndProductos();
                };
        }

        @org.springframework.beans.factory.annotation.Autowired
        private com.example.backend.backend.repository.CategoriaRepository categoriaRepository;
        @org.springframework.beans.factory.annotation.Autowired
        private com.example.backend.backend.repository.ProductoRepository productoRepository;

        private void seedCategoriasAndProductos() {
                // 1. Crear Categorías
                com.example.backend.backend.model.Categoria frutas = createCategoriaIfNotFound("Frutas",
                                "Frutas frescas de temporada");
                com.example.backend.backend.model.Categoria verduras = createCategoriaIfNotFound("Verduras",
                                "Verduras orgánicas y saludables");
                com.example.backend.backend.model.Categoria despensa = createCategoriaIfNotFound("Despensa",
                                "Productos de despensa y otros");

                // 2. Crear Productos
                // Frutas (FR)
                createProductoIfNotFound("Manzana Fuji", new java.math.BigDecimal("1200"), 100,
                                "Manzana dulce y crujiente",
                                "img/manzana.webp", frutas);
                createProductoIfNotFound("Naranja Valencia", new java.math.BigDecimal("1000"), 100,
                                "Naranja jugosa ideal para jugo", "img/naranja.jpg", frutas);
                createProductoIfNotFound("Plátano Cavendish", new java.math.BigDecimal("800"), 100,
                                "Plátano rico en potasio",
                                "img/platano.jpg", frutas);

                // Verduras (VR)
                createProductoIfNotFound("Zanahorias Orgánicas", new java.math.BigDecimal("900"), 100,
                                "Zanahorias cultivadas sin pesticidas", "img/zanahoria.jpg", verduras);
                createProductoIfNotFound("Espinacas Frescas", new java.math.BigDecimal("700"), 100,
                                "Hojas verdes llenas de hierro", "img/espinaca.jpg", verduras);
                createProductoIfNotFound("Pimientos Tricolores", new java.math.BigDecimal("1500"), 100,
                                "Mix de pimientos rojo, verde y amarillo", "img/pimiento.jpg", verduras);

                // Despensa/Otros (PO, PL)
                createProductoIfNotFound("Miel Orgánica", new java.math.BigDecimal("5000"), 50, "Miel pura de abejas",
                                "img/miel.png", despensa);
                createProductoIfNotFound("Quinua Orgánica", new java.math.BigDecimal("2000"), 50,
                                "Superalimento andino",
                                "img/quinoa.webp", despensa);
                createProductoIfNotFound("Leche Entera", new java.math.BigDecimal("1800"), 50, "Leche natural entera",
                                "img/leche.webp", despensa);
        }

        private com.example.backend.backend.model.Categoria createCategoriaIfNotFound(String nombre,
                        String descripcion) {
                return categoriaRepository.findByNombre(nombre)
                                .orElseGet(() -> {
                                        com.example.backend.backend.model.Categoria cat = com.example.backend.backend.model.Categoria
                                                        .builder()
                                                        .nombre(nombre)
                                                        .descripcion(descripcion)
                                                        .build();
                                        return categoriaRepository.save(cat);
                                });
        }

        private void createProductoIfNotFound(String nombre, java.math.BigDecimal precio, Integer stock,
                        String descripcion,
                        String imagen, com.example.backend.backend.model.Categoria categoria) {
                if (productoRepository.findByNombre(nombre).isEmpty()) {
                        com.example.backend.backend.model.Producto prod = com.example.backend.backend.model.Producto
                                        .builder()
                                        .nombre(nombre)
                                        .precio(precio)
                                        .stock(stock)
                                        .descripcion(descripcion)
                                        .imagen(imagen)
                                        .categoria(categoria)
                                        .build();
                        productoRepository.save(prod);
                        System.out.println("Producto creado: " + nombre);
                }
        }
}

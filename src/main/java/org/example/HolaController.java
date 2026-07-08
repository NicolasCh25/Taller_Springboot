package org.example;

import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class HolaController {

    private final PeliculaRepository peliculaRepository;

    public HolaController(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    // Inicialización automática de datos de prueba si la tabla está vacía
    @PostConstruct
    public void initData() {
        if (peliculaRepository.count() == 0) {
            Pelicula p1 = new Pelicula();
            p1.setTitulo("Matrix");
            p1.setGenero("Sci-Fi");
            p1.setAnio(1999);

            Pelicula p2 = new Pelicula();
            p2.setTitulo("Avatar");
            p2.setGenero("Accion");
            p2.setAnio(2009);

            Pelicula p3 = new Pelicula();
            p3.setTitulo("Interstellar");
            p3.setGenero("Sci-Fi");
            p3.setAnio(2014);

            peliculaRepository.save(p1);
            peliculaRepository.save(p2);
            peliculaRepository.save(p3);
        }
    }

    // 1. OBTENER TODAS LAS PELÍCULAS (GET)
    @GetMapping("/peliculas")
    public List<Pelicula> obtenerPeliculas() {
        return peliculaRepository.findAll();
    }

    // 2. OBTENER UNA PELÍCULA POR ID (GET)
    @GetMapping("/peliculas/{id}")
    public ResponseEntity<Pelicula> obtenerPorId(@PathVariable Integer id) {
        return peliculaRepository.findById(id)
                .map(pelicula -> ResponseEntity.ok(pelicula))
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. CREAR UNA NUEVA PELÍCULA (POST)
    @PostMapping("/peliculas")
    public Pelicula crearPelicula(@RequestBody Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    // 4. ACTUALIZAR UNA PELÍCULA EXISTENTE (PUT)
    @PutMapping("/peliculas/{id}")
    public ResponseEntity<Pelicula> actualizarPelicula(@PathVariable Integer id, @RequestBody Pelicula detalles) {
        return peliculaRepository.findById(id)
                .map(pelicula -> {
                    pelicula.setTitulo(detalles.getTitulo());
                    pelicula.setGenero(detalles.getGenero());
                    pelicula.setAnio(detalles.getAnio());
                    Pelicula actualizada = peliculaRepository.save(pelicula);
                    return ResponseEntity.ok(actualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. ELIMINAR UNA PELÍCULA (DELETE)
    @DeleteMapping("/peliculas/{id}")
    public ResponseEntity<Void> eliminarPelicula(@PathVariable Integer id) {
        return peliculaRepository.findById(id)
                .map(pelicula -> {
                    peliculaRepository.delete(pelicula);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // RUTA DE BIENVENIDA ORIGINAL
    @GetMapping("/hola")
    public String hola() {
        return "Hola desde Spring Boot";
    }

    // ENPOINT DE PRODUCTO ORIGINAL
    @GetMapping("/producto")
    public Producto obtenerProducto() {
        Producto p = new Producto();
        p.setId(1);
        p.setName("Laptop");
        p.setPrecio(2500);
        return p;
    }

    // ENDPOINT DE LISTA DE PRODUCTOS ORIGINAL
    @GetMapping("/productos")
    public List<Producto> obtenerProductos() {
        List<Producto> productos = new ArrayList<>();

        Producto p1 = new Producto();
        p1.setId(1);
        p1.setName("Laptop");
        p1.setPrecio(2500);

        Producto p2 = new Producto();
        p2.setId(2);
        p2.setName("Mouse");
        p2.setPrecio(25);

        Producto p3 = new Producto();
        p3.setId(3);
        p3.setName("Teclado");
        p3.setPrecio(45);

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);

        return productos;
    }
}
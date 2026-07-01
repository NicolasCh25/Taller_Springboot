package org.example;

import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HolaController {

    private final PeliculaRepository peliculaRepository;

    public HolaController(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    // 🔥 DATOS AUTOMÁTICOS AL INICIAR
    @PostConstruct
    public void initData() {

        if (peliculaRepository.count() == 0) {

            Pelicula p1 = new Pelicula();
            p1.setId(1);
            p1.setTitulo("Matrix");
            p1.setGenero("Sci-Fi");
            p1.setAnio(1999);

            Pelicula p2 = new Pelicula();
            p2.setId(2);
            p2.setTitulo("Avatar");
            p2.setGenero("Accion");
            p2.setAnio(2009);

            Pelicula p3 = new Pelicula();
            p3.setId(3);
            p3.setTitulo("Interstellar");
            p3.setGenero("Sci-Fi");
            p3.setAnio(2014);

            peliculaRepository.save(p1);
            peliculaRepository.save(p2);
            peliculaRepository.save(p3);
        }
    }

    @GetMapping("/hola")
    public String hola() {
        return "Hola desde Spring Boot";
    }

    @GetMapping("/producto")
    public Producto obtenerProducto() {
        Producto p = new Producto();
        p.setId(1);
        p.setName("Laptop");
        p.setPrecio(2500);
        return p;
    }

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

    @GetMapping("/peliculas")
    public List<Pelicula> obtenerPeliculas() {
        return peliculaRepository.findAll();
    }
}
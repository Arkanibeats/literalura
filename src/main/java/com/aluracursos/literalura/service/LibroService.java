package com.aluracursos.literalura.service;

import com.aluracursos.literalura.API.GutendexClient;
import com.aluracursos.literalura.model.Libro;
import com.aluracursos.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class LibroService {
    private final LibroRepository libroRepository;
    private final GutendexClient gutendexClient = new GutendexClient();

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public void buscarYGuardarLibros(String termino) {
        List<Libro> libros = gutendexClient.buscarLibros(termino);
        if (libros.isEmpty()) {
            System.out.println("🔍 No se encontraron libros.");
        } else {
            libros.forEach(libroRepository::save);
            System.out.println("✅ Libros guardados exitosamente.");
        }
    }

    public void listarLibros() {
        List<Libro> libros = libroRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("📚 No hay libros registrados.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    public void listarAutoresRegistrados() {
        List<Libro> libros = libroRepository.findAll();
        Set<String> autores = libros.stream()
                .map(Libro::getAutor)
                .collect(Collectors.toSet());

        System.out.println("👥 Autores registrados:");
        autores.forEach(System.out::println);
    }

    public void listarAutoresVivosEn(int año) {
        List<Libro> libros = libroRepository.findAll();
        Set<String> autoresVivos = libros.stream()
                .filter(libro -> libro.getAñoNacimiento() != null &&
                        libro.getAñoNacimiento() <= año &&
                        (libro.getAñoFallecimiento() == null || libro.getAñoFallecimiento() > año))
                .map(Libro::getAutor)
                .collect(Collectors.toSet());

        System.out.println("👤 Autores vivos en el año " + año + ":");
        if (autoresVivos.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
        } else {
            autoresVivos.forEach(System.out::println);
        }
    }
}
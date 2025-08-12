package com.aluracursos.literalura.model;



import jakarta.persistence.*;

@Entity
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    private String idioma;
    private Integer descargas;
    private Integer añoNacimiento;
    private Integer añoFallecimiento;

    public Libro() {}

    public Libro(String titulo, String autor, String idioma, Integer descargas,
                 Integer añoNacimiento, Integer añoFallecimiento) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.descargas = descargas;
        this.añoNacimiento = añoNacimiento;
        this.añoFallecimiento = añoFallecimiento;
    }

    @Override
    public String toString() {
        return "📖 Título: " + titulo +
                "\n👤 Autor: " + autor +
                "\n🌐 Idioma: " + idioma +
                "\n⬇️ Descargas: " + descargas +
                "\n🎂 Nacimiento: " + añoNacimiento +
                "\n🪦 Fallecimiento: " + (añoFallecimiento != null ? añoFallecimiento : "Vivo") + "\n";
    }

    // Getters y setters
    public String getAutor() { return autor; }
    public Integer getAñoNacimiento() { return añoNacimiento; }
    public Integer getAñoFallecimiento() { return añoFallecimiento; }
}
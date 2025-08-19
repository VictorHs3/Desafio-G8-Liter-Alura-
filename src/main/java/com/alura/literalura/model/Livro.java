package com.alura.literalura.model;

import jakarta.persistence.*;
import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    @ManyToOne
    private Autor autor;

    private String idiomas;

    private Double numeroDownloads;

    public Livro() {}

    public Livro(DadosLivro dadosLivro) {
        this.titulo = dadosLivro.titulo();
        this.idiomas = dadosLivro.idiomas() != null ? String.join(", ", dadosLivro.idiomas()) : "";
        this.numeroDownloads = dadosLivro.numeroDownloads();
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(String idiomas) {
        this.idiomas = idiomas;
    }

    public List<String> getIdiomasLista() {
        if (idiomas == null || idiomas.isEmpty()) {
            return List.of();
        }
        return Arrays.asList(idiomas.split(", "));
    }

    public Double getNumeroDownloads() {
        return numeroDownloads;
    }

    public void setNumeroDownloads(Double numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }

    @Override
    public String toString() {
        return String.format("""
            ----------- LIVRO -----------
            Título: %s
            Autor: %s
            Idioma: %s
            Número de downloads: %.0f
            ----------------------------
            """, titulo, 
            autor != null ? autor.getNome() : "N/A",
            idiomas,
            numeroDownloads != null ? numeroDownloads : 0.0);
    }
}

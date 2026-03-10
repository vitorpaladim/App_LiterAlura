package com.vitorpaladim.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titulo;
    
    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;
    
    @Column(length = 10)
    private String idioma;
    
    @Column(name = "numero_downloads")
    private Integer numeroDownloads;
    
    // Construtores
    public Livro() {
    }
    
    public Livro(String titulo, Autor autor, String idioma, Integer numeroDownloads) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.numeroDownloads = numeroDownloads;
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
    
    public String getIdioma() {
        return idioma;
    }
    
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
    
    public Integer getNumeroDownloads() {
        return numeroDownloads;
    }
    
    public void setNumeroDownloads(Integer numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }
    
    @Override
    public String toString() {
        return "\n----- LIVRO -----\n" +
               "Título: " + titulo + "\n" +
               "Autor: " + (autor != null ? autor.getNome() : "Desconhecido") + "\n" +
               "Idioma: " + idioma + "\n" +
               "Número de downloads: " + numeroDownloads + "\n" +
               "-----------------";
    }
}

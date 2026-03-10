package com.vitorpaladim.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LivroDTO {
    
    @JsonProperty("id")
    private Long id;
    
    @JsonProperty("title")
    private String titulo;
    
    @JsonProperty("authors")
    private List<AutorDTO> autores;
    
    @JsonProperty("languages")
    private List<String> idiomas;
    
    @JsonProperty("download_count")
    private Integer numeroDownloads;
    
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
    
    public List<AutorDTO> getAutores() {
        return autores;
    }
    
    public void setAutores(List<AutorDTO> autores) {
        this.autores = autores;
    }
    
    public List<String> getIdiomas() {
        return idiomas;
    }
    
    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }
    
    public Integer getNumeroDownloads() {
        return numeroDownloads;
    }
    
    public void setNumeroDownloads(Integer numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }
}

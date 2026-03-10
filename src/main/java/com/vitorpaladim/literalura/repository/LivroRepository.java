package com.vitorpaladim.literalura.repository;

import com.vitorpaladim.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    
    // Busca livro pelo título exato
    Optional<Livro> findByTitulo(String titulo);
    
    // Lista livros por idioma
    List<Livro> findByIdiomaOrderByTituloAsc(String idioma);
    
    // Lista todos os livros ordenados por título
    List<Livro> findAllByOrderByTituloAsc();
    
    // Verifica se já existe um livro com o título
    boolean existsByTitulo(String titulo);
}

package com.vitorpaladim.literalura.repository;

import com.vitorpaladim.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    
    // Busca autor pelo nome exato
    Optional<Autor> findByNome(String nome);
    
    // Lista autores vivos em determinado ano
    @Query("SELECT a FROM Autor a WHERE " +
           "(a.anoNascimento <= :ano) AND " +
           "(a.anoFalecimento IS NULL OR a.anoFalecimento >= :ano)")
    List<Autor> findAutoresVivosEmAno(@Param("ano") int ano);
    
    // Lista todos os autores ordenados por nome
    List<Autor> findAllByOrderByNomeAsc();
}

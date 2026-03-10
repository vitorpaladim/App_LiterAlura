package com.vitorpaladim.literalura.service;

import com.vitorpaladim.literalura.model.Autor;
import com.vitorpaladim.literalura.model.Livro;
import com.vitorpaladim.literalura.repository.AutorRepository;
import com.vitorpaladim.literalura.repository.LivroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class LiterAluraServiceTest {
    
    @Autowired
    private LivroRepository livroRepository;
    
    @Autowired
    private AutorRepository autorRepository;
    
    private Autor autor;
    private Livro livro;
    
    @BeforeEach
    void setUp() {
        // Limpa o banco antes de cada teste
        livroRepository.deleteAll();
        autorRepository.deleteAll();
        
        // Cria dados de teste
        autor = new Autor("Jane Austen", 1775, 1817);
        autor = autorRepository.save(autor);
        
        livro = new Livro("Pride and Prejudice", autor, "en", 45000);
        livro = livroRepository.save(livro);
    }
    
    @Test
    @DisplayName("Deve salvar um livro no banco de dados")
    void deveSalvarLivro() {
        Livro novoLivro = new Livro("Emma", autor, "en", 30000);
        Livro livroSalvo = livroRepository.save(novoLivro);
        
        assertNotNull(livroSalvo.getId());
        assertEquals("Emma", livroSalvo.getTitulo());
    }
    
    @Test
    @DisplayName("Deve buscar livro por título")
    void deveBuscarLivroPorTitulo() {
        var livroEncontrado = livroRepository.findByTitulo("Pride and Prejudice");
        
        assertTrue(livroEncontrado.isPresent());
        assertEquals("Pride and Prejudice", livroEncontrado.get().getTitulo());
    }
    
    @Test
    @DisplayName("Deve listar livros por idioma")
    void deveListarLivrosPorIdioma() {
        List<Livro> livrosEmIngles = livroRepository.findByIdiomaOrderByTituloAsc("en");
        
        assertFalse(livrosEmIngles.isEmpty());
        assertEquals(1, livrosEmIngles.size());
        assertEquals("en", livrosEmIngles.get(0).getIdioma());
    }
    
    @Test
    @DisplayName("Deve verificar se autor estava vivo em determinado ano")
    void deveVerificarSeAutorEstavaVivo() {
        assertTrue(autor.estaVivo(1800));
        assertTrue(autor.estaVivo(1817));
        assertFalse(autor.estaVivo(1820));
    }
    
    @Test
    @DisplayName("Deve listar autores vivos em determinado ano")
    void deveListarAutoresVivos() {
        List<Autor> autoresVivos = autorRepository.findAutoresVivosEmAno(1800);
        
        assertFalse(autoresVivos.isEmpty());
        assertEquals(1, autoresVivos.size());
        assertEquals("Jane Austen", autoresVivos.get(0).getNome());
    }
    
    @Test
    @DisplayName("Deve verificar se livro já existe no banco")
    void deveVerificarSeLivroExiste() {
        assertTrue(livroRepository.existsByTitulo("Pride and Prejudice"));
        assertFalse(livroRepository.existsByTitulo("Livro Inexistente"));
    }
    
    @Test
    @DisplayName("Deve retornar lista vazia quando não há livros no idioma")
    void deveRetornarListaVaziaQuandoNaoHaLivrosNoIdioma() {
        List<Livro> livrosEmPortugues = livroRepository.findByIdiomaOrderByTituloAsc("pt");
        
        assertTrue(livrosEmPortugues.isEmpty());
    }
    
    @Test
    @DisplayName("Deve contar total de livros cadastrados")
    void deveContarTotalDeLivros() {
        long total = livroRepository.count();
        
        assertEquals(1, total);
    }
}

package com.vitorpaladim.literalura.service;

import com.vitorpaladim.literalura.dto.AutorDTO;
import com.vitorpaladim.literalura.dto.GutendexResponse;
import com.vitorpaladim.literalura.dto.LivroDTO;
import com.vitorpaladim.literalura.model.Autor;
import com.vitorpaladim.literalura.model.Livro;
import com.vitorpaladim.literalura.repository.AutorRepository;
import com.vitorpaladim.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LiterAluraService {
    
    @Autowired
    private GutendexService gutendexService;
    
    @Autowired
    private LivroRepository livroRepository;
    
    @Autowired
    private AutorRepository autorRepository;
    
    @Transactional
    public void buscarERegistrarLivro(String titulo) {
        System.out.println("\nBuscando livro na API Gutendex...");
        
        GutendexResponse response = gutendexService.buscarLivroPorTitulo(titulo);
        
        if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
            System.out.println("Nenhum livro encontrado com esse título.");
            return;
        }
        
        LivroDTO livroDTO = response.getResults().get(0);
        
        // Verifica se o livro já existe no banco
        if (livroRepository.existsByTitulo(livroDTO.getTitulo())) {
            System.out.println("\nEste livro já está registrado no banco de dados!");
            return;
        }
        
        // Processa o autor
        Autor autor = null;
        if (livroDTO.getAutores() != null && !livroDTO.getAutores().isEmpty()) {
            AutorDTO autorDTO = livroDTO.getAutores().get(0);
            
            // Verifica se o autor já existe
            Optional<Autor> autorExistente = autorRepository.findByNome(autorDTO.getNome());
            
            if (autorExistente.isPresent()) {
                autor = autorExistente.get();
            } else {
                // Cria novo autor
                autor = new Autor(
                    autorDTO.getNome(),
                    autorDTO.getAnoNascimento(),
                    autorDTO.getAnoFalecimento()
                );
                autor = autorRepository.save(autor);
            }
        }
        
        // Cria o livro
        String idioma = livroDTO.getIdiomas() != null && !livroDTO.getIdiomas().isEmpty() 
                ? livroDTO.getIdiomas().get(0) 
                : "desconhecido";
        
        Livro livro = new Livro(
            livroDTO.getTitulo(),
            autor,
            idioma,
            livroDTO.getNumeroDownloads()
        );
        
        livroRepository.save(livro);
        
        System.out.println("\n✓ Livro registrado com sucesso!");
        System.out.println(livro);
    }
    
    public void listarLivrosRegistrados() {
        List<Livro> livros = livroRepository.findAllByOrderByTituloAsc();
        
        if (livros.isEmpty()) {
            System.out.println("\nNenhum livro registrado ainda.");
            return;
        }
        
        System.out.println("\n===== LIVROS REGISTRADOS =====");
        livros.forEach(System.out::println);
    }
    
    public void listarAutores() {
        List<Autor> autores = autorRepository.findAllByOrderByNomeAsc();
        
        if (autores.isEmpty()) {
            System.out.println("\nNenhum autor registrado ainda.");
            return;
        }
        
        System.out.println("\n===== AUTORES REGISTRADOS =====");
        autores.forEach(autor -> {
            System.out.println("\n" + autor);
            System.out.println("Livros: " + autor.getLivros().size());
        });
    }
    
    public void listarAutoresVivosEmAno(int ano) {
        List<Autor> autores = autorRepository.findAutoresVivosEmAno(ano);
        
        if (autores.isEmpty()) {
            System.out.println("\nNenhum autor encontrado vivo em " + ano + ".");
            return;
        }
        
        System.out.println("\n===== AUTORES VIVOS EM " + ano + " =====");
        autores.forEach(System.out::println);
    }
    
    public void listarLivrosPorIdioma(String idioma) {
        List<Livro> livros = livroRepository.findByIdiomaOrderByTituloAsc(idioma);
        
        if (livros.isEmpty()) {
            System.out.println("\nNenhum livro encontrado no idioma: " + idioma);
            return;
        }
        
        System.out.println("\n===== LIVROS EM " + idioma.toUpperCase() + " =====");
        livros.forEach(System.out::println);
    }
    
    public void exibirEstatisticas() {
        long totalLivros = livroRepository.count();
        long totalAutores = autorRepository.count();
        
        System.out.println("\n===== ESTATÍSTICAS =====");
        System.out.println("Total de livros: " + totalLivros);
        System.out.println("Total de autores: " + totalAutores);
    }
}

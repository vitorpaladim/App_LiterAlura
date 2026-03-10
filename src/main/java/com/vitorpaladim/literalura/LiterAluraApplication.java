package com.vitorpaladim.literalura;

import com.vitorpaladim.literalura.service.LiterAluraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {
    
    @Autowired
    private LiterAluraService literAluraService;
    
    private Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        SpringApplication.run(LiterAluraApplication.class, args);
    }
    
    @Override
    public void run(String... args) throws Exception {
        exibirBanner();
        exibirMenu();
    }
    
    private void exibirBanner() {
        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║               📚  LITERALURA - v1.0  📚                  ║");
        System.out.println("║          Catálogo de Livros do Projeto Gutenberg        ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println("\n");
    }
    
    private void exibirMenu() {
        int opcao = -1;
        
        while (opcao != 0) {
            System.out.println("\n╔══════════════════════════════════════════════════════════╗");
            System.out.println("║                    MENU PRINCIPAL                        ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out.println("║  1 - Buscar livro pelo título                           ║");
            System.out.println("║  2 - Listar livros registrados                           ║");
            System.out.println("║  3 - Listar autores registrados                          ║");
            System.out.println("║  4 - Listar autores vivos em determinado ano             ║");
            System.out.println("║  5 - Listar livros em um determinado idioma              ║");
            System.out.println("║  6 - Exibir estatísticas                                 ║");
            System.out.println("║  0 - Sair                                                ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
            System.out.print("\nEscolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                
                switch (opcao) {
                    case 1:
                        buscarLivro();
                        break;
                    case 2:
                        literAluraService.listarLivrosRegistrados();
                        break;
                    case 3:
                        literAluraService.listarAutores();
                        break;
                    case 4:
                        listarAutoresVivosEmAno();
                        break;
                    case 5:
                        listarLivrosPorIdioma();
                        break;
                    case 6:
                        literAluraService.exibirEstatisticas();
                        break;
                    case 0:
                        System.out.println("\n👋 Obrigado por usar o LiterAlura! Até logo!");
                        break;
                    default:
                        System.out.println("\n⚠️  Opção inválida! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\n⚠️  Por favor, digite um número válido!");
                opcao = -1;
            } catch (Exception e) {
                System.out.println("\n❌ Erro: " + e.getMessage());
                opcao = -1;
            }
        }
        
        scanner.close();
    }
    
    private void buscarLivro() {
        System.out.print("\nDigite o título do livro: ");
        String titulo = scanner.nextLine();
        
        if (titulo == null || titulo.trim().isEmpty()) {
            System.out.println("⚠️  Título não pode ser vazio!");
            return;
        }
        
        literAluraService.buscarERegistrarLivro(titulo);
    }
    
    private void listarAutoresVivosEmAno() {
        System.out.print("\nDigite o ano: ");
        try {
            int ano = Integer.parseInt(scanner.nextLine());
            literAluraService.listarAutoresVivosEmAno(ano);
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Por favor, digite um ano válido!");
        }
    }
    
    private void listarLivrosPorIdioma() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║               IDIOMAS DISPONÍVEIS                        ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  en - Inglês                                             ║");
        System.out.println("║  es - Espanhol                                           ║");
        System.out.println("║  fr - Francês                                            ║");
        System.out.println("║  pt - Português                                          ║");
        System.out.println("║  de - Alemão                                             ║");
        System.out.println("║  it - Italiano                                           ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        
        System.out.print("\nDigite o código do idioma: ");
        String idioma = scanner.nextLine();
        
        if (idioma == null || idioma.trim().isEmpty()) {
            System.out.println("⚠️  Idioma não pode ser vazio!");
            return;
        }
        
        literAluraService.listarLivrosPorIdioma(idioma.toLowerCase());
    }
}

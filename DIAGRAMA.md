# 📊 Diagrama de Classes - LiterAlura

## Estrutura do Projeto

```mermaid
classDiagram
    class Livro {
        -Long id
        -String titulo
        -Autor autor
        -String idioma
        -Integer numeroDownloads
        +getTitulo() String
        +getAutor() Autor
        +toString() String
    }
    
    class Autor {
        -Long id
        -String nome
        -Integer anoNascimento
        -Integer anoFalecimento
        -List~Livro~ livros
        +getNome() String
        +estaVivo(int ano) boolean
        +getLivros() List~Livro~
        +toString() String
    }
    
    class LivroRepository {
        <<interface>>
        +findByTitulo(String) Optional~Livro~
        +findByIdiomaOrderByTituloAsc(String) List~Livro~
        +findAllByOrderByTituloAsc() List~Livro~
        +existsByTitulo(String) boolean
    }
    
    class AutorRepository {
        <<interface>>
        +findByNome(String) Optional~Autor~
        +findAutoresVivosEmAno(int) List~Autor~
        +findAllByOrderByNomeAsc() List~Autor~
    }
    
    class LiterAluraService {
        -GutendexService gutendexService
        -LivroRepository livroRepository
        -AutorRepository autorRepository
        +buscarERegistrarLivro(String)
        +listarLivrosRegistrados()
        +listarAutores()
        +listarAutoresVivosEmAno(int)
        +listarLivrosPorIdioma(String)
        +exibirEstatisticas()
    }
    
    class GutendexService {
        -HttpClient httpClient
        -ObjectMapper objectMapper
        +buscarLivroPorTitulo(String) GutendexResponse
    }
    
    class LivroDTO {
        -Long id
        -String titulo
        -List~AutorDTO~ autores
        -List~String~ idiomas
        -Integer numeroDownloads
    }
    
    class AutorDTO {
        -String nome
        -Integer anoNascimento
        -Integer anoFalecimento
    }
    
    class GutendexResponse {
        -int count
        -List~LivroDTO~ results
    }
    
    class LiterAluraApplication {
        -LiterAluraService literAluraService
        -Scanner scanner
        +main(String[])
        +run(String...)
        -exibirMenu()
        -buscarLivro()
    }
    
    Autor "1" -- "0..*" Livro : possui
    Livro "*" --> "1" Autor : pertence a
    
    LivroRepository ..> Livro : gerencia
    AutorRepository ..> Autor : gerencia
    
    LiterAluraService --> LivroRepository : usa
    LiterAluraService --> AutorRepository : usa
    LiterAluraService --> GutendexService : usa
    
    GutendexService ..> GutendexResponse : retorna
    GutendexResponse --> LivroDTO : contém
    LivroDTO --> AutorDTO : referencia
    
    LiterAluraApplication --> LiterAluraService : usa
    
    LiterAluraService ..> Livro : cria
    LiterAluraService ..> Autor : cria
```

## Relacionamentos

### Entidades JPA

**Livro ↔ Autor**
- Um Autor pode ter vários Livros (OneToMany)
- Um Livro pertence a um Autor (ManyToOne)
- Relacionamento bidirecional com cascade ALL

### Camada de Serviço

**LiterAluraService** é o coração da aplicação:
- Orquestra a busca na API Gutendex
- Gerencia persistência através dos Repositories
- Transforma DTOs em Entidades
- Fornece todas as funcionalidades do menu

### Camada de Dados

**Repositories** (Spring Data JPA):
- Estendem JpaRepository
- Fornecem métodos CRUD automáticos
- Contêm queries personalizadas (JPQL)

### Integração Externa

**GutendexService**:
- Consome API REST externa
- Usa HttpClient nativo do Java
- Retorna DTOs mapeados com Jackson

## Fluxo de Dados

```
Usuário → Menu → LiterAluraService
                       ↓
                 GutendexService → API Gutendex
                       ↓
                 Converte DTO → Entidade
                       ↓
                 AutorRepository/LivroRepository
                       ↓
                 PostgreSQL Database
```

## Pacotes

```
com.vitorpaladim.literalura
├── model/              # Entidades JPA
│   ├── Livro
│   └── Autor
├── repository/         # Interfaces Spring Data
│   ├── LivroRepository
│   └── AutorRepository
├── service/           # Lógica de negócio
│   ├── LiterAluraService
│   └── GutendexService
├── dto/               # Data Transfer Objects
│   ├── LivroDTO
│   ├── AutorDTO
│   └── GutendexResponse
└── LiterAluraApplication  # Classe principal
```

## Tecnologias por Camada

| Camada | Tecnologias |
|--------|-------------|
| **Apresentação** | Console interativo (Scanner) |
| **Serviço** | Spring Boot, @Service, @Transactional |
| **Persistência** | Spring Data JPA, Hibernate |
| **Banco de Dados** | PostgreSQL |
| **Integração** | HttpClient, Jackson |
| **Build** | Maven |

## Padrões de Projeto Utilizados

- **Repository Pattern**: Abstração da camada de dados
- **DTO Pattern**: Separação entre API e modelo de domínio
- **Service Layer**: Lógica de negócio centralizada
- **Dependency Injection**: Injeção de dependências do Spring
- **Builder Pattern**: Construção de objetos (implícito no Spring)

---

Este diagrama ajuda a visualizar a arquitetura do projeto e entender como as classes interagem entre si.

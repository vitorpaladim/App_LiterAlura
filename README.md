# 📚 LiterAlura - Catálogo de Livros

Bem-vindo ao **LiterAlura**! Este é um projeto de catálogo de livros desenvolvido em Java com Spring Boot, que consome a API do Projeto Gutenberg (Gutendex) e armazena informações sobre livros e autores em um banco de dados PostgreSQL.

## 🎯 Sobre o Projeto

O LiterAlura nasceu como um desafio para praticar conceitos de desenvolvimento backend, integração com APIs externas e persistência de dados. A ideia é simples: buscar livros na API Gutendex, salvá-los no banco de dados e permitir consultas diversas sobre o catálogo.

É aquele tipo de projeto que você vai construindo aos poucos e, quando vê, já tem um catálogo cheio de clássicos da literatura! 📖

## ✨ Funcionalidades

- **Buscar livro pelo título**: Conecta-se à API Gutendex e registra o livro no banco de dados
- **Listar livros registrados**: Exibe todos os livros salvos, ordenados alfabeticamente
- **Listar autores**: Mostra todos os autores cadastrados
- **Listar autores vivos em determinado ano**: Filtra autores que estavam vivos em um ano específico
- **Listar livros por idioma**: Busca livros em idiomas como inglês, português, espanhol, etc.
- **Estatísticas**: Mostra números gerais do catálogo

## 🛠️ Tecnologias Utilizadas

- **Java 17**: Linguagem de programação
- **Spring Boot 3.2.2**: Framework para desenvolvimento da aplicação
- **Spring Data JPA**: Para persistência de dados
- **PostgreSQL**: Banco de dados relacional
- **Maven**: Gerenciamento de dependências
- **API Gutendex**: Fonte dos dados de livros

## 📋 Pré-requisitos

Antes de começar, você vai precisar ter instalado na sua máquina:

- **Java JDK 17** ou superior ([Download aqui](https://www.oracle.com/java/technologies/downloads/))
- **PostgreSQL** ([Download aqui](https://www.postgresql.org/download/))
- **Maven** (geralmente já vem com IDEs como IntelliJ ou Eclipse)
- Uma IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code)

## 🚀 Como Executar o Projeto

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/LiterAlura_VITORPALADIM.git
cd LiterAlura_VITORPALADIM
```

### 2. Configure o banco de dados

Abra o PostgreSQL e crie um banco de dados:

```sql
CREATE DATABASE literalura_db;
```

### 3. Configure as credenciais

Edite o arquivo `src/main/resources/application.properties` e ajuste as credenciais do seu banco:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura_db
spring.datasource.username=seu_usuario_postgres
spring.datasource.password=sua_senha_postgres
```

### 4. Execute o projeto

Com Maven instalado, execute:

```bash
mvn spring-boot:run
```

Ou se preferir usar sua IDE:
- Abra o projeto
- Localize a classe `LiterAluraApplication.java`
- Execute como uma aplicação Java

### 5. Interaja com o sistema

Quando o projeto iniciar, você verá um menu interativo no console. É só escolher as opções e começar a explorar!

## 📖 Como Usar

### Menu Principal

```
╔══════════════════════════════════════════════════════════╗
║                    MENU PRINCIPAL                        ║
╠══════════════════════════════════════════════════════════╣
║  1 - Buscar livro pelo título                           ║
║  2 - Listar livros registrados                           ║
║  3 - Listar autores registrados                          ║
║  4 - Listar autores vivos em determinado ano             ║
║  5 - Listar livros em um determinado idioma              ║
║  6 - Exibir estatísticas                                 ║
║  0 - Sair                                                ║
╚══════════════════════════════════════════════════════════╝
```

### Exemplos de Uso

**Buscar um livro:**
```
Escolha uma opção: 1
Digite o título do livro: Pride and Prejudice

Buscando livro na API Gutendex...
✓ Livro registrado com sucesso!

----- LIVRO -----
Título: Pride and Prejudice
Autor: Austen, Jane
Idioma: en
Número de downloads: 45892
-----------------
```

**Listar autores vivos em 1900:**
```
Escolha uma opção: 4
Digite o ano: 1900

===== AUTORES VIVOS EM 1900 =====

Autor: Wilde, Oscar
Ano de nascimento: 1854
Ano de falecimento: 1900
```

### Códigos de Idioma

- `en` - Inglês
- `pt` - Português
- `es` - Espanhol
- `fr` - Francês
- `de` - Alemão
- `it` - Italiano

## 🗂️ Estrutura do Projeto

```
LiterAlura_VITORPALADIM/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/vitorpaladim/literalura/
│       │       ├── model/              # Entidades JPA
│       │       ├── repository/         # Repositórios
│       │       ├── service/            # Lógica de negócio
│       │       ├── dto/                # Objetos de transferência
│       │       └── LiterAluraApplication.java
│       └── resources/
│           └── application.properties  # Configurações
├── pom.xml                             # Dependências Maven
└── README.md
```

## 🎨 Detalhes Técnicos

### Relacionamentos entre Entidades

- Um **Autor** pode ter vários **Livros** (OneToMany)
- Um **Livro** pertence a um **Autor** (ManyToOne)

### Consultas Personalizadas

O projeto utiliza consultas JPQL personalizadas, como:

```java
@Query("SELECT a FROM Autor a WHERE " +
       "(a.anoNascimento <= :ano) AND " +
       "(a.anoFalecimento IS NULL OR a.anoFalecimento >= :ano)")
List<Autor> findAutoresVivosEmAno(@Param("ano") int ano);
```

## 🤝 Contribuindo

Contribuições são sempre bem-vindas! Se você tem alguma sugestão para melhorar o projeto:

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/MinhaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona minha feature'`)
4. Push para a branch (`git push origin feature/MinhaFeature`)
5. Abra um Pull Request

## 📝 Ideias para Melhorias Futuras

- [ ] Adicionar busca de livros por autor
- [ ] Implementar filtros combinados
- [ ] Criar uma interface web com React ou Angular
- [ ] Adicionar sistema de favoritos
- [ ] Implementar cache para otimizar consultas
- [ ] Adicionar testes unitários e de integração
- [ ] Criar relatórios em PDF dos livros

## 🐛 Problemas Conhecidos

Se você encontrar algum problema:

1. Verifique se o PostgreSQL está rodando
2. Confirme se as credenciais no `application.properties` estão corretas
3. Certifique-se de que a porta 8080 não está sendo usada
4. Verifique sua conexão com a internet (necessária para buscar livros)

## 📄 Licença

Este projeto foi desenvolvido como parte de um desafio educacional e está disponível para uso livre.

## 👨‍💻 Autor

Desenvolvido com ☕ e 📚 por **Vitor Paladim**

---

⭐ Se este projeto te ajudou de alguma forma, considere dar uma estrela no repositório!

**Divirta-se explorando os clássicos da literatura! 📖✨**

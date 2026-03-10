# ❓ FAQ - Perguntas Frequentes

## 📚 Sobre o Projeto

### O que é o LiterAlura?

LiterAlura é um catálogo de livros que consome a API Gutendex (Projeto Gutenberg) e armazena informações sobre livros e autores em um banco de dados PostgreSQL. É um projeto educacional focado em backend com Spring Boot.

### Preciso pagar para usar?

Não! O projeto é totalmente gratuito e open source. A API Gutendex também é gratuita e não requer autenticação.

### Posso usar para aprender Spring Boot?

Com certeza! Este projeto é ideal para quem está aprendendo:
- Spring Boot e Spring Data JPA
- Integração com APIs REST
- Persistência de dados com PostgreSQL
- Relacionamentos entre entidades
- Consultas personalizadas com JPQL

## 🛠️ Instalação e Configuração

### Quais são os requisitos mínimos?

- Java 17 ou superior
- PostgreSQL (ou Docker)
- Maven (geralmente vem com IDEs)
- 2GB de RAM disponível
- Conexão com internet (para buscar livros)

### Posso usar outro banco de dados?

Sim! Você pode adaptar para usar:
- MySQL
- MariaDB
- H2 (apenas para desenvolvimento)

Basta alterar as dependências no `pom.xml` e as configurações no `application.properties`.

### Como sei se a instalação funcionou?

Quando você executar o projeto, deve ver:
1. O banner do LiterAlura
2. O menu interativo
3. Nenhum erro de conexão com o banco
4. Capacidade de buscar e salvar livros

### Posso usar Docker?

Sim! Temos um `docker-compose.yml` pronto. Veja o arquivo `DOCKER.md` para instruções detalhadas.

## 🎮 Uso da Aplicação

### Como busco um livro?

1. Escolha opção 1 no menu
2. Digite o título do livro (pode ser parcial)
3. O sistema busca na API Gutendex
4. Se encontrar, salva automaticamente no banco

Exemplos:
- "Pride and Prejudice"
- "Moby Dick"
- "Alice in Wonderland"

### Por que um livro não foi encontrado?

Possíveis motivos:
- O livro não está no Projeto Gutenberg
- Erro de digitação no título
- Problemas de conexão com a internet
- O livro está com título diferente na API

### Como vejo livros em português?

1. Escolha opção 5 no menu
2. Digite `pt` quando perguntado
3. Serão listados apenas livros em português

### O que são os códigos de idioma?

São códigos ISO 639-1:
- `en` = Inglês
- `pt` = Português
- `es` = Espanhol
- `fr` = Francês
- `de` = Alemão
- `it` = Italiano

### Posso buscar por autor?

Atualmente não, mas é uma ótima feature para contribuir! A busca é apenas por título via API.

## 🐛 Problemas Comuns

### "Connection refused" ao iniciar

**Causas:**
- PostgreSQL não está rodando
- Credenciais erradas
- Porta 5432 bloqueada

**Soluções:**
1. Inicie o PostgreSQL
2. Verifique `application.properties`
3. Teste conexão com pgAdmin

### "Table doesn't exist"

**Causa:** Hibernate não criou as tabelas

**Solução:**
Verifique se `spring.jpa.hibernate.ddl-auto=update` está no `application.properties`

### "Port 8080 already in use"

**Causa:** Outra aplicação usando a porta 8080

**Solução:**
Altere no `application.properties`:
```properties
server.port=8081
```

### Livro duplicado não é salvo

Isso é proposital! O sistema verifica se o livro já existe antes de salvar.

### API não responde

**Causas:**
- Sem internet
- API Gutendex temporariamente fora
- Firewall bloqueando

**Solução:**
1. Verifique sua internet
2. Tente mais tarde
3. Verifique firewall

## 💻 Desenvolvimento

### Como adiciono novos campos?

1. Adicione o campo na entidade (ex: `Livro.java`)
2. Adicione no DTO se vier da API
3. Hibernate atualiza o banco automaticamente

### Como crio novas consultas?

Adicione métodos no Repository:
```java
List<Livro> findByTituloContaining(String titulo);
```

### Posso mudar o banco para MySQL?

Sim! Altere:

**pom.xml:**
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
</dependency>
```

**application.properties:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/literalura_db
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

### Como executo os testes?

```bash
mvn test
```

Os testes usam H2 em memória, não afetam seu banco PostgreSQL.

## 🚀 Implantação

### Posso colocar em produção?

O projeto foi feito para fins educacionais, mas pode ser adaptado para produção com:
- Variáveis de ambiente para credenciais
- HTTPS
- Rate limiting
- Cache
- Monitoramento

### Como faço deploy?

Opções:
1. **Heroku** (com PostgreSQL addon)
2. **Railway** (suporta Spring Boot)
3. **AWS/Azure** (com RDS para banco)
4. **VPS própria** (Digital Ocean, Linode)

### Preciso de domínio?

Não é obrigatório, mas recomendado para produção.

## 📖 API Gutendex

### Quantos livros estão disponíveis?

Mais de 70.000 livros do Projeto Gutenberg!

### Posso buscar por categoria?

A API suporta, mas não implementamos ainda. Contribuições são bem-vindas!

### Há limite de requisições?

Não há limite oficial, mas seja responsável. Não faça centenas de requisições seguidas.

### Os livros estão em domínio público?

Sim! Todos os livros do Projeto Gutenberg são de domínio público.

## 🤝 Contribuição

### Como posso contribuir?

Veja o arquivo `CONTRIBUTING.md` para detalhes. Algumas ideias:
- Adicionar testes
- Melhorar documentação
- Criar interface web
- Adicionar novas funcionalidades

### Encontrei um bug, o que faço?

1. Verifique se já não foi reportado
2. Abra uma Issue no GitHub
3. Descreva o problema detalhadamente
4. Inclua prints se possível

### Posso fazer um fork?

Sim! O projeto é open source (MIT License). Fork à vontade!

## 📚 Aprendizado

### É bom para iniciantes?

Sim! O projeto cobre conceitos fundamentais de forma prática.

### Que conceitos vou aprender?

- API REST com Spring Boot
- JPA e relacionamentos
- Consultas JPQL
- Integração com APIs externas
- Persistência de dados
- Boas práticas Java

### Preciso saber Spring Boot antes?

Conhecimento básico ajuda, mas o código está bem documentado e você pode aprender fazendo.

## 🎯 Próximos Passos

### Quais features estão planejadas?

- Interface web
- Busca por autor
- Sistema de favoritos
- Exportar para PDF
- API REST própria
- Cache de requisições

### Posso sugerir features?

Sim! Abra uma Issue com a tag `enhancement`.

---

**Não encontrou sua resposta? Abra uma Issue no GitHub! 🚀**

# 📝 Changelog

Todas as mudanças notáveis neste projeto serão documentadas neste arquivo.

O formato é baseado em [Keep a Changelog](https://keepachangelog.com/pt-BR/1.0.0/),
e este projeto adere ao [Semantic Versioning](https://semver.org/lang/pt-BR/).

## [1.0.0] - 2024-03-10

### 🎉 Release Inicial

#### ✨ Adicionado
- Integração com API Gutendex para busca de livros
- Sistema de persistência com PostgreSQL
- Menu interativo via console
- Busca de livros pelo título
- Listagem de livros registrados
- Listagem de autores registrados
- Filtro de autores por ano (vivos em determinado ano)
- Filtro de livros por idioma
- Estatísticas do catálogo
- Relacionamento OneToMany entre Autor e Livro
- Validação para evitar livros duplicados
- Queries personalizadas com JPQL
- Testes unitários com JUnit 5 e H2
- Suporte a Docker e Docker Compose
- Scripts de setup para Windows e Linux/Mac
- Documentação completa em Markdown

#### 🛠️ Tecnologias
- Java 17
- Spring Boot 3.2.2
- Spring Data JPA
- PostgreSQL
- Maven
- Jackson para JSON
- HttpClient para requisições HTTP

#### 📚 Documentação
- README.md completo com instruções
- Guia de configuração do PostgreSQL
- FAQ com perguntas frequentes
- Guia de contribuição
- Diagrama de classes
- Documentação Docker
- Scripts SQL úteis

#### 🐳 DevOps
- Dockerfile para containerização
- Docker Compose para orquestração
- Scripts de setup automatizados
- Arquivo .gitignore configurado

## [Planejado] - Próximas Versões

### [1.1.0] - Melhorias de Funcionalidade
#### Planejado
- [ ] Busca de livros por autor
- [ ] Paginação de resultados
- [ ] Ordenação customizável
- [ ] Cache de requisições à API
- [ ] Favoritar livros
- [ ] Notas pessoais sobre livros

### [1.2.0] - Interface Web
#### Planejado
- [ ] API REST para frontend
- [ ] Interface web com React
- [ ] Dashboard com estatísticas
- [ ] Gráficos interativos
- [ ] Sistema de busca avançada

### [2.0.0] - Features Avançadas
#### Planejado
- [ ] Sistema de usuários
- [ ] Listas de leitura
- [ ] Recomendações personalizadas
- [ ] Exportação para PDF
- [ ] Integração com outras APIs de livros
- [ ] Modo offline

---

## Tipos de Mudanças

- `✨ Adicionado`: para novas funcionalidades
- `🔄 Modificado`: para mudanças em funcionalidades existentes
- `❌ Removido`: para funcionalidades removidas
- `🐛 Corrigido`: para correção de bugs
- `🔒 Segurança`: para correções de vulnerabilidades

## Como Contribuir para o Changelog

Ao fazer uma contribuição significativa:

1. Adicione uma entrada na seção `[Não Lançado]`
2. Use o formato: `- Descrição da mudança (#número-da-PR)`
3. Categorize apropriadamente
4. Seja claro e conciso

Exemplo:
```markdown
### ✨ Adicionado
- Sistema de favoritos para livros (#42)
- Exportação de lista de leitura para PDF (#45)
```

---

**[Não Lançado]**: https://github.com/seu-usuario/LiterAlura_VITORPALADIM/compare/v1.0.0...HEAD
**[1.0.0]**: https://github.com/seu-usuario/LiterAlura_VITORPALADIM/releases/tag/v1.0.0

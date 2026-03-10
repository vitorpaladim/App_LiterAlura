# 🤝 Guia de Contribuição

Obrigado por considerar contribuir com o LiterAlura! Este documento contém diretrizes para tornar o processo de contribuição mais fácil e eficaz para todos.

## 🌟 Como Posso Contribuir?

### Reportando Bugs

Se você encontrou um bug:

1. Verifique se o bug já não foi reportado nas [Issues](../../issues)
2. Se não foi, abra uma nova issue incluindo:
   - Título descritivo
   - Passos para reproduzir o problema
   - Comportamento esperado vs. comportamento atual
   - Screenshots (se aplicável)
   - Informações do ambiente (SO, versão do Java, etc.)

### Sugerindo Melhorias

Tem uma ideia para melhorar o projeto?

1. Abra uma issue com a tag `enhancement`
2. Descreva detalhadamente sua sugestão
3. Explique por que seria útil para o projeto

### Contribuindo com Código

1. **Fork o repositório**

2. **Clone seu fork**
   ```bash
   git clone https://github.com/seu-usuario/LiterAlura_VITORPALADIM.git
   ```

3. **Crie uma branch para sua feature**
   ```bash
   git checkout -b feature/minha-nova-feature
   ```

4. **Faça suas alterações**
   - Siga as convenções de código do projeto
   - Adicione comentários quando necessário
   - Mantenha o código limpo e organizado

5. **Teste suas alterações**
   - Certifique-se de que tudo funciona
   - Teste cenários diferentes

6. **Commit suas mudanças**
   ```bash
   git add .
   git commit -m "feat: adiciona nova funcionalidade X"
   ```

7. **Push para seu fork**
   ```bash
   git push origin feature/minha-nova-feature
   ```

8. **Abra um Pull Request**
   - Descreva claramente o que foi alterado
   - Referencie issues relacionadas

## 📝 Padrões de Código

### Nomenclatura

- **Classes**: PascalCase (`LivroService`, `AutorRepository`)
- **Métodos**: camelCase (`buscarLivro`, `listarAutores`)
- **Constantes**: UPPER_SNAKE_CASE (`BASE_URL`, `MAX_RESULTS`)
- **Pacotes**: lowercase (`com.vitorpaladim.literalura.service`)

### Convenções de Commit

Use mensagens de commit claras e descritivas:

```
feat: adiciona busca de livros por categoria
fix: corrige erro ao salvar autor sem data
docs: atualiza README com novas instruções
style: formata código segundo padrão do projeto
refactor: reorganiza estrutura de pacotes
test: adiciona testes para LivroService
```

### Estrutura de Código

- Mantenha métodos pequenos e focados
- Use nomes descritivos para variáveis
- Evite código duplicado
- Comente apenas quando necessário (código limpo é auto-explicativo)

## 🧪 Testes

Ao adicionar novas funcionalidades:

- Escreva testes para seu código
- Garanta que todos os testes existentes passem
- Teste casos extremos e cenários de erro

## 📚 Documentação

- Atualize o README.md se necessário
- Documente classes e métodos complexos
- Mantenha os comentários atualizados

## 🎯 Áreas que Precisam de Ajuda

Algumas ideias para contribuir:

- [ ] Adicionar testes unitários
- [ ] Melhorar tratamento de erros
- [ ] Adicionar validação de entrada
- [ ] Criar interface web
- [ ] Implementar cache
- [ ] Adicionar mais idiomas
- [ ] Melhorar performance de consultas
- [ ] Adicionar Docker support

## ❓ Dúvidas?

Se tiver alguma dúvida:

- Abra uma issue com a tag `question`
- Entre em contato através das issues do projeto

## 📜 Código de Conduta

- Seja respeitoso e profissional
- Aceite críticas construtivas
- Foque no que é melhor para o projeto
- Seja paciente com iniciantes

## 🎉 Reconhecimento

Todos os contribuidores serão reconhecidos no README do projeto!

---

**Obrigado por contribuir para tornar o LiterAlura melhor! 🚀📚**

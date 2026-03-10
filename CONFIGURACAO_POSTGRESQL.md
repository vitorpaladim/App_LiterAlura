# 🐘 Guia de Configuração do PostgreSQL para LiterAlura

Este guia vai te ajudar a configurar o PostgreSQL passo a passo para o projeto LiterAlura.

## 📥 Instalação do PostgreSQL

### Windows

1. Baixe o instalador em: https://www.postgresql.org/download/windows/
2. Execute o instalador
3. Durante a instalação:
   - Defina uma senha para o usuário `postgres` (anote essa senha!)
   - Porta padrão: 5432
   - Locale: deixe o padrão
4. Marque a opção para instalar o pgAdmin 4 (interface gráfica)

### Linux (Ubuntu/Debian)

```bash
sudo apt update
sudo apt install postgresql postgresql-contrib
```

### macOS

```bash
brew install postgresql@14
brew services start postgresql@14
```

## 🔧 Configuração Inicial

### 1. Acessar o PostgreSQL

**Pelo terminal (psql):**

Windows:
```bash
psql -U postgres
```

Linux/macOS:
```bash
sudo -u postgres psql
```

**Pelo pgAdmin:**
- Abra o pgAdmin 4
- Conecte-se ao servidor local
- Digite a senha que você definiu

### 2. Criar o Banco de Dados

No terminal psql ou no pgAdmin, execute:

```sql
CREATE DATABASE literalura_db;
```

### 3. Criar um Usuário Específico (Opcional mas Recomendado)

```sql
-- Criar usuário
CREATE USER literalura_user WITH PASSWORD 'senha_segura123';

-- Dar permissões
GRANT ALL PRIVILEGES ON DATABASE literalura_db TO literalura_user;

-- Conectar ao banco
\c literalura_db

-- Dar permissões no schema public
GRANT ALL ON SCHEMA public TO literalura_user;
```

### 4. Verificar a Criação

```sql
-- Listar todos os bancos de dados
\l

-- Conectar ao banco criado
\c literalura_db

-- Ver as tabelas (inicialmente vazio)
\dt
```

## ⚙️ Configurar application.properties

Abra o arquivo `src/main/resources/application.properties` e configure:

### Opção 1: Usando o usuário postgres (padrão)

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura_db
spring.datasource.username=postgres
spring.datasource.password=sua_senha_do_postgres
```

### Opção 2: Usando o usuário específico criado

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura_db
spring.datasource.username=literalura_user
spring.datasource.password=senha_segura123
```

## 🔍 Comandos Úteis do psql

```bash
\l                  # Listar bancos de dados
\c nome_do_banco    # Conectar a um banco
\dt                 # Listar tabelas
\d nome_tabela      # Descrever estrutura de uma tabela
\du                 # Listar usuários
\q                  # Sair do psql
```

## 🐛 Problemas Comuns

### Erro: "FATAL: password authentication failed"

**Solução:**
- Verifique se a senha está correta no `application.properties`
- Tente resetar a senha do usuário:

```sql
ALTER USER postgres PASSWORD 'nova_senha';
```

### Erro: "Connection refused"

**Solução:**
- Verifique se o PostgreSQL está rodando:

Windows:
```bash
# Verificar serviço
services.msc
# Procure por "postgresql" e veja se está "Running"
```

Linux:
```bash
sudo systemctl status postgresql
sudo systemctl start postgresql
```

macOS:
```bash
brew services list
brew services restart postgresql@14
```

### Erro: "database does not exist"

**Solução:**
```sql
CREATE DATABASE literalura_db;
```

### Porta 5432 em uso

**Solução:**
- Verifique se já tem outro PostgreSQL rodando
- Ou altere a porta no `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/literalura_db
```

## 📊 Visualizar Dados com pgAdmin

1. Abra o pgAdmin 4
2. Expanda: Servers > PostgreSQL > Databases > literalura_db
3. Clique com botão direito em "literalura_db" > Query Tool
4. Execute queries SQL diretamente

## 🔒 Dicas de Segurança

1. **NUNCA** commit o arquivo `application.properties` com senhas reais
2. Use variáveis de ambiente para produção:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

3. Adicione `application.properties` no `.gitignore`

## ✅ Checklist de Configuração

- [ ] PostgreSQL instalado
- [ ] Banco de dados `literalura_db` criado
- [ ] Credenciais configuradas no `application.properties`
- [ ] PostgreSQL rodando (serviço ativo)
- [ ] Conexão testada com sucesso

## 🆘 Precisa de Ajuda?

Se algo não funcionou:

1. Verifique os logs do Spring Boot ao iniciar a aplicação
2. Teste a conexão com o PostgreSQL usando pgAdmin
3. Confirme que a porta 5432 está acessível
4. Verifique se o firewall não está bloqueando a conexão

---

**Pronto! Agora você está pronto para rodar o LiterAlura! 🚀**

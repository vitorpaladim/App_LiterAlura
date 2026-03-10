# 🐳 Guia Docker - LiterAlura

Este guia mostra como executar o LiterAlura usando Docker, facilitando a configuração do ambiente.

## 📋 Pré-requisitos

- Docker instalado ([Instruções de instalação](https://docs.docker.com/get-docker/))
- Docker Compose instalado (geralmente já vem com o Docker Desktop)

## 🚀 Executando com Docker Compose (Recomendado)

### Opção 1: Build e Execução Completa

```bash
# Construir e iniciar os containers
docker-compose up --build

# Ou em modo detached (segundo plano)
docker-compose up -d --build
```

Isso irá:
1. Criar o container do PostgreSQL
2. Compilar a aplicação
3. Criar o container da aplicação
4. Conectar tudo automaticamente

### Opção 2: Apenas Executar (se já foi construído antes)

```bash
docker-compose up
```

### Interagindo com a Aplicação

Como a aplicação é interativa (menu de console), você precisa se conectar ao container:

```bash
# Ver containers rodando
docker ps

# Conectar ao container da aplicação
docker attach literalura-app
```

Para sair sem parar o container: `Ctrl+P` seguido de `Ctrl+Q`

## 🛑 Parando os Containers

```bash
# Parar os containers
docker-compose down

# Parar e remover volumes (CUIDADO: apaga os dados do banco!)
docker-compose down -v
```

## 🔧 Apenas PostgreSQL com Docker

Se quiser rodar apenas o PostgreSQL no Docker e a aplicação localmente:

```bash
# Subir apenas o PostgreSQL
docker-compose up postgres

# Configure o application.properties para:
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura_db
spring.datasource.username=literalura_user
spring.datasource.password=literalura_pass123
```

## 📊 Acessando o Banco de Dados

### Via linha de comando

```bash
docker exec -it literalura-postgres psql -U literalura_user -d literalura_db
```

### Via pgAdmin ou DBeaver

Use as seguintes credenciais:
- **Host**: localhost
- **Port**: 5432
- **Database**: literalura_db
- **Username**: literalura_user
- **Password**: literalura_pass123

## 🔍 Comandos Úteis do Docker

```bash
# Ver logs da aplicação
docker logs literalura-app

# Ver logs em tempo real
docker logs -f literalura-app

# Ver logs do PostgreSQL
docker logs literalura-postgres

# Executar comandos no container
docker exec -it literalura-app bash

# Ver status dos containers
docker-compose ps

# Rebuild apenas um serviço
docker-compose up --build app
```

## 🗂️ Persistência de Dados

Os dados do PostgreSQL são salvos em um volume Docker chamado `postgres_data`. Isso significa que:

- Os dados persistem mesmo se você parar os containers
- Para limpar tudo: `docker-compose down -v`

## 🐛 Troubleshooting

### "Port 5432 already in use"

Se você já tem PostgreSQL rodando localmente:

**Opção 1**: Pare o PostgreSQL local
```bash
# Windows
net stop postgresql-x64-14

# Linux
sudo systemctl stop postgresql
```

**Opção 2**: Mude a porta no docker-compose.yml
```yaml
postgres:
  ports:
    - "5433:5432"  # Usa porta 5433 no host
```

### "Cannot connect to database"

1. Verifique se o PostgreSQL está healthy:
   ```bash
   docker-compose ps
   ```

2. Aguarde alguns segundos após iniciar os containers

3. Verifique os logs:
   ```bash
   docker logs literalura-postgres
   ```

### Container reiniciando constantemente

```bash
# Ver os logs para identificar o erro
docker logs literalura-app

# Reconstruir do zero
docker-compose down
docker-compose build --no-cache
docker-compose up
```

## 🔄 Atualizando o Código

Quando você fizer mudanças no código:

```bash
# Rebuild e restart
docker-compose up --build
```

## 🧹 Limpeza Completa

Para remover tudo relacionado ao projeto:

```bash
# Parar e remover containers, volumes e redes
docker-compose down -v

# Remover imagens
docker rmi literalura_vitorpaladim-app
docker rmi postgres:15-alpine

# Limpar sistema (cuidado!)
docker system prune -a
```

## 📝 Notas Importantes

1. **Dados**: Use `docker-compose down -v` apenas se quiser apagar todos os dados
2. **Performance**: A primeira execução é mais lenta (download de imagens e build)
3. **Recursos**: Docker precisa de recursos do sistema, configure adequadamente
4. **Produção**: Para produção, use variáveis de ambiente e secrets adequados

## ✅ Checklist Docker

- [ ] Docker instalado
- [ ] Docker Compose instalado
- [ ] Portas 8080 e 5432 disponíveis
- [ ] `docker-compose up --build` executado com sucesso
- [ ] Conseguiu se conectar ao container: `docker attach literalura-app`
- [ ] Menu da aplicação está funcionando

---

**Pronto! Agora você tem o LiterAlura rodando em containers! 🎉**

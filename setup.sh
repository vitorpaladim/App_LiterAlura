#!/bin/bash

# Script de Setup do LiterAlura
# Este script facilita a configuração inicial do projeto

echo "╔══════════════════════════════════════════════════════════╗"
echo "║         LiterAlura - Script de Configuração             ║"
echo "╚══════════════════════════════════════════════════════════╝"
echo ""

# Verifica se Java está instalado
echo " Verificando Java..."
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | awk -F '"' '/version/ {print $2}')
    echo "✓ Java encontrado: $JAVA_VERSION"
else
    echo " Java não encontrado!"
    echo "   Instale Java 17 ou superior: https://www.oracle.com/java/technologies/downloads/"
    exit 1
fi

# Verifica se Maven está instalado
echo ""
echo "🔍 Verificando Maven..."
if command -v mvn &> /dev/null; then
    MVN_VERSION=$(mvn -version | head -n 1)
    echo "✓ Maven encontrado: $MVN_VERSION"
else
    echo "❌ Maven não encontrado!"
    echo "   Instale Maven: https://maven.apache.org/install.html"
    exit 1
fi

# Verifica se PostgreSQL está instalado
echo ""
echo "🔍 Verificando PostgreSQL..."
if command -v psql &> /dev/null; then
    PG_VERSION=$(psql --version)
    echo "✓ PostgreSQL encontrado: $PG_VERSION"
else
    echo "⚠️  PostgreSQL não encontrado!"
    echo "   Instale PostgreSQL: https://www.postgresql.org/download/"
    echo "   Ou use Docker: docker-compose up postgres"
fi

echo ""
echo "╔══════════════════════════════════════════════════════════╗"
echo "║           Configuração do Banco de Dados                ║"
echo "╚══════════════════════════════════════════════════════════╝"
echo ""

read -p "Digite o nome do banco de dados [literalura_db]: " DB_NAME
DB_NAME=${DB_NAME:-literalura_db}

read -p "Digite o usuário do PostgreSQL [postgres]: " DB_USER
DB_USER=${DB_USER:-postgres}

read -sp "Digite a senha do PostgreSQL: " DB_PASS
echo ""

# Cria o arquivo application.properties
echo ""
echo "📝 Criando arquivo de configuração..."

cat > src/main/resources/application.properties << EOF
# Configurações do Banco de Dados PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASS}
spring.datasource.driver-class-name=org.postgresql.Driver

# Configurações do JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Configurações da aplicação
server.port=8080
EOF

echo "✓ Arquivo application.properties criado!"

# Pergunta se quer criar o banco de dados
echo ""
read -p "Deseja criar o banco de dados agora? (s/n): " CREATE_DB

if [ "$CREATE_DB" = "s" ] || [ "$CREATE_DB" = "S" ]; then
    echo ""
    echo "🗄️  Criando banco de dados..."
    PGPASSWORD=$DB_PASS psql -U $DB_USER -h localhost -c "CREATE DATABASE ${DB_NAME};" 2>/dev/null
    
    if [ $? -eq 0 ]; then
        echo "✓ Banco de dados criado com sucesso!"
    else
        echo "⚠️  Banco de dados já existe ou ocorreu um erro"
    fi
fi

# Pergunta se quer compilar o projeto
echo ""
read -p "Deseja compilar o projeto agora? (s/n): " COMPILE

if [ "$COMPILE" = "s" ] || [ "$COMPILE" = "S" ]; then
    echo ""
    echo "🔨 Compilando projeto..."
    mvn clean install -DskipTests
    
    if [ $? -eq 0 ]; then
        echo "✓ Projeto compilado com sucesso!"
    else
        echo "❌ Erro ao compilar o projeto"
        exit 1
    fi
fi

echo ""
echo "╔══════════════════════════════════════════════════════════╗"
echo "║              Configuração Concluída! 🎉                  ║"
echo "╚══════════════════════════════════════════════════════════╝"
echo ""
echo "Para executar o projeto:"
echo "  mvn spring-boot:run"
echo ""
echo "Ou com sua IDE favorita:"
echo "  Execute a classe LiterAluraApplication.java"
echo ""
echo "Boa leitura! 📚"

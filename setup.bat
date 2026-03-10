@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

echo ╔══════════════════════════════════════════════════════════╗
echo ║         LiterAlura - Script de Configuração             ║
echo ╚══════════════════════════════════════════════════════════╝
echo.

:: Verifica Java
echo 🔍 Verificando Java...
java -version >nul 2>&1
if errorlevel 1 (
    echo ❌ Java não encontrado!
    echo    Instale Java 17 ou superior: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
) else (
    echo ✓ Java encontrado
)

:: Verifica Maven
echo.
echo 🔍 Verificando Maven...
mvn -version >nul 2>&1
if errorlevel 1 (
    echo ❌ Maven não encontrado!
    echo    Instale Maven: https://maven.apache.org/install.html
    pause
    exit /b 1
) else (
    echo ✓ Maven encontrado
)

:: Verifica PostgreSQL
echo.
echo 🔍 Verificando PostgreSQL...
psql --version >nul 2>&1
if errorlevel 1 (
    echo ⚠️  PostgreSQL não encontrado!
    echo    Instale PostgreSQL: https://www.postgresql.org/download/
    echo    Ou use Docker: docker-compose up postgres
)

echo.
echo ╔══════════════════════════════════════════════════════════╗
echo ║           Configuração do Banco de Dados                ║
echo ╚══════════════════════════════════════════════════════════╝
echo.

set /p DB_NAME="Digite o nome do banco de dados [literalura_db]: "
if "%DB_NAME%"=="" set DB_NAME=literalura_db

set /p DB_USER="Digite o usuário do PostgreSQL [postgres]: "
if "%DB_USER%"=="" set DB_USER=postgres

set /p DB_PASS="Digite a senha do PostgreSQL: "

:: Cria o arquivo application.properties
echo.
echo 📝 Criando arquivo de configuração...

(
echo # Configurações do Banco de Dados PostgreSQL
echo spring.datasource.url=jdbc:postgresql://localhost:5432/%DB_NAME%
echo spring.datasource.username=%DB_USER%
echo spring.datasource.password=%DB_PASS%
echo spring.datasource.driver-class-name=org.postgresql.Driver
echo.
echo # Configurações do JPA/Hibernate
echo spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
echo spring.jpa.hibernate.ddl-auto=update
echo spring.jpa.show-sql=true
echo spring.jpa.properties.hibernate.format_sql=true
echo.
echo # Configurações da aplicação
echo server.port=8080
) > src\main\resources\application.properties

echo ✓ Arquivo application.properties criado!

:: Pergunta se quer criar o banco
echo.
set /p CREATE_DB="Deseja criar o banco de dados agora? (s/n): "
if /i "%CREATE_DB%"=="s" (
    echo.
    echo 🗄️  Criando banco de dados...
    set PGPASSWORD=%DB_PASS%
    psql -U %DB_USER% -h localhost -c "CREATE DATABASE %DB_NAME%;" 2>nul
    if errorlevel 1 (
        echo ⚠️  Banco de dados já existe ou ocorreu um erro
    ) else (
        echo ✓ Banco de dados criado com sucesso!
    )
)

:: Pergunta se quer compilar
echo.
set /p COMPILE="Deseja compilar o projeto agora? (s/n): "
if /i "%COMPILE%"=="s" (
    echo.
    echo 🔨 Compilando projeto...
    call mvn clean install -DskipTests
    if errorlevel 1 (
        echo ❌ Erro ao compilar o projeto
        pause
        exit /b 1
    ) else (
        echo ✓ Projeto compilado com sucesso!
    )
)

echo.
echo ╔══════════════════════════════════════════════════════════╗
echo ║              Configuração Concluída! 🎉                  ║
echo ╚══════════════════════════════════════════════════════════╝
echo.
echo Para executar o projeto:
echo   mvn spring-boot:run
echo.
echo Ou com sua IDE favorita:
echo   Execute a classe LiterAluraApplication.java
echo.
echo Boa leitura! 📚
echo.
pause

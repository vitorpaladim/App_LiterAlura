-- Scripts SQL úteis para o projeto LiterAlura

-- 1. Criar o banco de dados
CREATE DATABASE literalura_db;

-- 2. Conectar ao banco de dados
\c literalura_db;

-- 3. Verificar tabelas criadas
SELECT table_name 
FROM information_schema.tables 
WHERE table_schema = 'public';

-- 4. Consultar todos os livros
SELECT * FROM livros ORDER BY titulo;

-- 5. Consultar todos os autores
SELECT * FROM autores ORDER BY nome;

-- 6. Consultar livros com seus autores
SELECT 
    l.titulo AS livro,
    a.nome AS autor,
    l.idioma,
    l.numero_downloads
FROM livros l
LEFT JOIN autores a ON l.autor_id = a.id
ORDER BY l.titulo;

-- 7. Contar livros por idioma
SELECT 
    idioma,
    COUNT(*) AS quantidade
FROM livros
GROUP BY idioma
ORDER BY quantidade DESC;

-- 8. Autores com mais livros cadastrados
SELECT 
    a.nome,
    COUNT(l.id) AS total_livros
FROM autores a
LEFT JOIN livros l ON l.autor_id = a.id
GROUP BY a.id, a.nome
ORDER BY total_livros DESC;

-- 9. Livros mais baixados
SELECT 
    titulo,
    numero_downloads
FROM livros
ORDER BY numero_downloads DESC
LIMIT 10;

-- 10. Autores nascidos em determinado século (exemplo: século 19)
SELECT nome, ano_nascimento, ano_falecimento
FROM autores
WHERE ano_nascimento BETWEEN 1800 AND 1899
ORDER BY ano_nascimento;

-- 11. Limpar todas as tabelas (cuidado!)
TRUNCATE TABLE livros CASCADE;
TRUNCATE TABLE autores CASCADE;

-- 12. Deletar o banco de dados (cuidado!)
-- DROP DATABASE literalura_db;

-- 13. Ver estrutura da tabela livros
\d livros;

-- 14. Ver estrutura da tabela autores
\d autores;

-- 15. Buscar livros por parte do título (case insensitive)
SELECT * FROM livros 
WHERE LOWER(titulo) LIKE LOWER('%pride%');

-- Script para configuração inicial do banco de dados LiterAlura
-- Execute este script no PostgreSQL antes de executar a aplicação

-- Criar o banco de dados (execute como superuser)
CREATE DATABASE literalura;

-- Conectar ao banco literalura
\c literalura;

-- Criar usuário específico (opcional)
-- CREATE USER literalura_user WITH PASSWORD 'literalura_pass';
-- GRANT ALL PRIVILEGES ON DATABASE literalura TO literalura_user;

-- As tabelas serão criadas automaticamente pelo Hibernate
-- Mas você pode verificar se foram criadas corretamente:

-- Verificar tabelas criadas
-- \dt

-- Exemplos de consultas úteis:

-- Ver todos os livros
-- SELECT l.titulo, a.nome as autor, l.idiomas, l.numero_downloads 
-- FROM livros l 
-- LEFT JOIN autores a ON l.autor_id = a.id;

-- Ver todos os autores com seus livros
-- SELECT a.nome, a.ano_nascimento, a.ano_falecimento, 
--        COUNT(l.id) as total_livros
-- FROM autores a 
-- LEFT JOIN livros l ON a.id = l.autor_id 
-- GROUP BY a.id, a.nome, a.ano_nascimento, a.ano_falecimento;

-- Livros por idioma
-- SELECT idiomas, COUNT(*) as total 
-- FROM livros 
-- GROUP BY idiomas;

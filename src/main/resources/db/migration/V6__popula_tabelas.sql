-- 1. INSERTS PARA ALUNO
INSERT INTO aluno (nome, matricula, email, bairro, cep, complemento, numero, uf, cidade) VALUES
                                                                                             ('Ana Clara Silva', '20260001', 'ana.silva@email.com', 'Centro', '97010-000', 'Apto 302', '450', 'RS', 'Santa Maria'),
                                                                                             ('Bruno Oliveira Santos', '20260002', 'bruno.santos@email.com', 'Camobi', '97105-900', 'Casa', '1280', 'RS', 'Santa Maria'),
                                                                                             ('Camila Ferreira Costa', '20260003', 'camila.costa@email.com', 'Nossa Senhora de Lourdes', '97050-000', 'Bloco B, Ap 101', '890', 'RS', 'Santa Maria'),
                                                                                             ('Daniel Souza Lima', '20260004', 'daniel.lima@email.com', 'Bom Fim', '90035-000', NULL, '215', 'RS', 'Porto Alegre'),
                                                                                             ('Eduarda Rocha Alves', '20260005', 'eduarda.alves@email.com', 'Moinhos de Vento', '90570-000', 'Sala 405', '1020', 'RS', 'Porto Alegre'),
                                                                                             ('Felipe Mendes Pereira', '20260006', 'felipe.pereira@email.com', 'Pinheiros', '05422-000', 'Apto 12', '330', 'SP', 'São Paulo'),
                                                                                             ('Gabriela Martins Dias', '20260007', 'gabriela.dias@email.com', 'Copacabana', '22041-001', 'Cobertura', '710', 'RJ', 'Rio de Janeiro'),
                                                                                             ('Henrique Barbosa Gomes', '20260008', 'henrique.gomes@email.com', 'Savassi', '30130-000', NULL, '540', 'MG', 'Belo Horizonte');

-- 2. INSERTS PARA DISCIPLINA
INSERT INTO disciplina (nome, descricao, area_conhecimento) VALUES
                                                                ('Matemática I', 'Álgebra linear e funções de primeiro grau', 'Ciências Exatas'),
                                                                ('Física Geral', 'Mecânica clássica, cinemática e leis de Newton', 'Ciências da Natureza'),
                                                                ('Língua Portuguesa', 'Gramática normativa e interpretação textual', 'Linguagens'),
                                                                ('História do Brasil', 'Período colonial até a República Velha', 'Ciências Humanas'),
                                                                ('Biologia Celular', 'Estrutura celular, organelas e divisão mitótica', 'Ciências da Natureza'),
                                                                ('Algoritmos e Programação', 'Lógica de programação e estruturas de dados', 'Tecnologia');

-- 3. INSERTS PARA TURMA
-- (Assumindo que os IDs de disciplina gerados foram de 1 a 6)
INSERT INTO turma (codigo_turma, id_disciplina) VALUES
                                                    ('MAT-2026-A', 1),
                                                    ('MAT-2026-B', 1),
                                                    ('FIS-2026-A', 2),
                                                    ('POR-2026-A', 3),
                                                    ('HIS-2026-A', 4),
                                                    ('BIO-2026-A', 5),
                                                    ('ALG-2026-A', 6);

-- 4. INSERTS PARA TURMA_ALUNO (Matrículas)
-- (Assumindo IDs de turma de 1 a 7 e IDs de aluno de 1 a 8)
INSERT INTO turma_aluno (id_turma, id_aluno) VALUES
                                                 (1, 1), (1, 2), (1, 3), (1, 4), -- Alunos 1 a 4 na turma MAT-2026-A
                                                 (2, 5), (2, 6), (2, 7), (2, 8), -- Alunos 5 a 8 na turma MAT-2026-B
                                                 (3, 1), (3, 3), (3, 5), (3, 7), -- Alunos ímpares na turma FIS-2026-A
                                                 (4, 2), (4, 4), (4, 6), (4, 8), -- Alunos pares na turma POR-2026-A
                                                 (5, 1), (5, 2), (5, 5), (5, 6), -- Alunos na turma HIS-2026-A
                                                 (6, 3), (6, 4), (6, 7), (6, 8), -- Alunos na turma BIO-2026-A
                                                 (7, 1), (7, 2), (7, 6), (7, 8); -- Alunos na turma ALG-2026-A
INSERT INTO usuario(login, senha, permissao) VALUES
('professor@gmail.com', '$2a$10$lTCF31/UXQf/fR0kLzKNWO8ZLQuWX50dPSXeza8EqVQWExZahHUZC', 'ROLE_PROFESSOR'),
('aluno@gmail.com', '$2a$10$wYISiwNrUFbXpfg9.DrN9uKj5DbXZKUcr20Ofe7OdLcLWVZQvSQo2', 'ROLE_ALUNO');
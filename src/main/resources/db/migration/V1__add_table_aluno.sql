create table if not exists aluno(
                                    id_aluno serial not null primary key,
                                    uuid UUID default gen_random_uuid(),
    nome varchar(50) not null,
    matricula char(8) not null unique,
    email varchar(100) not null unique,
    bairro varchar(100) not null,
    cep char(9) not null,
    complemento varchar(50),
    numero varchar(20),
    uf char(2) not null,
    cidade varchar(50) not null
    );
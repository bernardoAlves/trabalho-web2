create table if not exists disciplina(
                                         id_disciplina serial not null primary key,
                                         uuid UUID default gen_random_uuid(),
    nome varchar(50) not null,
    descricao varchar(50) not null,
    area_conhecimento varchar(50) not null
    );
create table if not exists turma(
                                    id_turma serial not null primary key,
                                    uuid UUID default gen_random_uuid(),
    codigo_turma varchar(50) not null,
    id_disciplina int,
    foreign key(id_disciplina) references disciplina(id_disciplina)
    );
create table if not exists turma_aluno(
                                          id_turma int not null,
                                          id_aluno int not null,
                                          primary key(id_turma, id_aluno),
    foreign key(id_turma) references turma(id_turma),
    foreign key(id_aluno) references aluno(id_aluno)
    );
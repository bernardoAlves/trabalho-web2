package com.example.colegio.service;

import com.example.colegio.model.Aluno;
import com.example.colegio.model.Disciplina;
import com.example.colegio.model.Turma;
import com.example.colegio.repository.AlunoRepository;
import com.example.colegio.repository.DisciplinaRepository;
import com.example.colegio.repository.TurmaRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public TurmaService(TurmaRepository turmaRepository,
                        AlunoRepository alunoRepository,
                        DisciplinaRepository disciplinaRepository) {
        this.turmaRepository = turmaRepository;
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    public Turma getTurmaByUuid(String uuid) {
        Turma t = this.turmaRepository.findByUuid(UUID.fromString(uuid)).orElse(null);
        if (t == null) {
            throw new NoSuchElementException("Não há turma com o uuid informado");
        }
        return t;
    }
    public List<Turma> getTurmas() {
        return this.turmaRepository.findAll();
    }
    @Transactional
    public Turma saveTurma(Turma turma) {
        return this.turmaRepository.save(turma);
    }
    @Transactional
    public Turma updateTurmaByUuid(Turma turma) {

        Turma t = this.turmaRepository.getReferenceByUuid(turma.getUuid()).orElse(null);

        if (t == null) {
            throw new NoSuchElementException("Não há turma com o uuid informado.");
        }

        t.setCodigoTurma(turma.getCodigoTurma());
        t.setDisciplina(turma.getDisciplina());

        if (turma.getAlunos() != null) {
            t.getAlunos().clear();
            t.getAlunos().addAll(turma.getAlunos());
        }

        return this.turmaRepository.save(t);
    }

    @Transactional
    public boolean deleteTurmaByUuid(Turma turma) {
        Turma t = this.turmaRepository.getReferenceByUuid(turma.getUuid()).orElse(null);

        if (t == null) {
            throw new NoSuchElementException("Não há turma com o uuid informado.");
        }
        t.getAlunos().clear();
        this.turmaRepository.deleteById(t.getIdTurma());
        return true;
    }

    @Transactional
    public Turma addAluno(Aluno aluno, String turmaUuid) {
        Aluno a = this.alunoRepository.findByUuid(aluno.getUuid()).orElse(null);

        if (a == null) {
            a = this.alunoRepository.save(aluno);
        }

        Turma turma = this.turmaRepository.findByUuid(UUID.fromString(turmaUuid)).orElseThrow();

        if (a.getTurmas().stream().map(t -> t.getUuid().toString()).toList().contains(turmaUuid)) {
            throw new RuntimeException("O aluno já está vinculado a essa turma.");
        }

        turma.getAlunos().add(a);

        return this.turmaRepository.save(turma);
    }

    @Transactional
    public boolean removeAluno(Aluno aluno, String turmaUuid) {
        UUID uuidFromRequest = UUID.fromString(turmaUuid);

        Aluno a = this.alunoRepository.findByUuid(aluno.getUuid()).orElseThrow(() -> {
            return new NoSuchElementException("Aluno não encontrado");
        });
        Turma t = this.turmaRepository.findByUuid(uuidFromRequest).orElseThrow(() -> {
            return new NoSuchElementException("Turma não encontrada");
        });
        t.setAlunos(
                t.getAlunos()
                        .stream()
                        .filter(al -> !al.getUuid().toString().equals(a.getUuid().toString()))
                        .collect(Collectors.toList())
        );
        this.turmaRepository.save(t);
        return true;
    }
    @Transactional
    public Turma updateDisciplinaVinculadaByUuid(String uuidTurma, String uuidDisciplina) {
        Turma turma = this.turmaRepository.findByUuid(UUID.fromString(uuidTurma)).orElseThrow(() -> new NoSuchElementException("Turma não encontrada"));
        Disciplina disciplina = this.disciplinaRepository.findByUuid(UUID.fromString(uuidDisciplina)).orElseThrow(() -> new NoSuchElementException("Disciplina não encontrada"));

        turma.setDisciplina(disciplina);

        this.turmaRepository.save(turma);
        return turma;
    }
}

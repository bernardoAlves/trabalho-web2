package com.example.colegio.service;

import com.example.colegio.model.Aluno;
import com.example.colegio.repository.AlunoRepository;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public Aluno getAlunoByUuid(String uuid) {
        Aluno a = this.alunoRepository.findByUuid(UUID.fromString(uuid)).orElse(null);
        if (a == null) {
            throw new NoSuchElementException("Não há aluno com o uuid informado");
        }
        return a;
    }
    public List<Aluno> getAlunos() {
        return this.alunoRepository.findAll();
    }
    @Transactional
    public Aluno saveAluno(Aluno aluno) {
        return this.alunoRepository.save(aluno);
    }
    @Transactional
    public Aluno updateAlunoByUuid(Aluno aluno) {
        Aluno a = this.alunoRepository.getReferenceByUuid(aluno.getUuid()).orElse(null);

        if (a == null) {
            throw new NoSuchElementException("Não há aluno com o uuid informado.");
        }

        a.setEmail(aluno.getEmail());
        a.setEndereco(aluno.getEndereco());
        a.setMatricula(aluno.getMatricula());
        a.setNome(aluno.getNome());

        return this.alunoRepository.save(a);
    }

    @Transactional
    public boolean deleteAlunoByUuid(Aluno aluno) {
        Aluno a = this.alunoRepository.getReferenceByUuid(aluno.getUuid()).orElse(null);

        if (a == null) {
            throw new NoSuchElementException("Não há aluno com o uuid informado.");
        }

        this.alunoRepository.deleteById(a.getIdAluno());
        return true;
    }
}

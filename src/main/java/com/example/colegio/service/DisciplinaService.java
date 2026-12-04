package com.example.colegio.service;


import com.example.colegio.model.Disciplina;
import com.example.colegio.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository) {
        this.disciplinaRepository = disciplinaRepository;
    }

    public Disciplina getDisciplinaByUuid(String uuid) {
        return this.disciplinaRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(() -> {
            return new NoSuchElementException("Disciplina não encontrada");
        });
    }

    public List<Disciplina> getDisciplinas() {
        return this.disciplinaRepository.findAll();
    }
    @Transactional
    public Disciplina saveDisciplina(Disciplina disciplina) {
        return this.disciplinaRepository.save(disciplina);
    }
    @Transactional
    public Disciplina updateDisciplinaByUuid(Disciplina disciplina) {
        Disciplina d = this.disciplinaRepository.getReferenceByUuid((disciplina.getUuid())).orElse(null);

        if (d == null) {
            throw new NoSuchElementException("Não há disciplina com o uuid informado.");
        }

        d.setNome(disciplina.getNome());
        d.setDescricao(disciplina.getDescricao());
        d.setAreaConhecimento(disciplina.getAreaConhecimento());

        return this.disciplinaRepository.save(d);
    }

    @Transactional
    public boolean deleteDisciplinaByUuid(Disciplina disciplina) {
        Disciplina d = this.disciplinaRepository.getReferenceByUuid(disciplina.getUuid()).orElse(null);

        if (d == null) {
            throw new NoSuchElementException("Não há disciplina com o uuid informado.");
        }

        this.disciplinaRepository.deleteById(d.getIdDisciplina());
        return true;
    }
}

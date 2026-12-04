package com.example.colegio.repository;

import com.example.colegio.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    Optional<Aluno> findByUuid(UUID uuid);
    Optional<Aluno> getReferenceByUuid(UUID uuid);

    Aluno findAlunoByUuid(UUID uuid);
}

package com.example.colegio.repository;

import com.example.colegio.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    Optional<Disciplina> getReferenceByUuid(UUID uuid);

    Optional<Disciplina> findByUuid(UUID uuid);
}

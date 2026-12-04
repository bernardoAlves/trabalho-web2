package com.example.colegio.repository;

import com.example.colegio.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
    Optional<Turma> findByUuid(UUID uuid);
    Optional<Turma> getReferenceByUuid(UUID uuid);
}

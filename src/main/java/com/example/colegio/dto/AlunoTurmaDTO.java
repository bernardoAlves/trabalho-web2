package com.example.colegio.dto;

import com.example.colegio.model.Aluno;
import com.example.colegio.model.Turma;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Valid
public class AlunoTurmaDTO {
    private Aluno aluno;
    private Turma turma;
}

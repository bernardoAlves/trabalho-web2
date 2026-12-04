package com.example.colegio.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "aluno")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Entidade de aluno")
public class Aluno {

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAluno;
    @UuidGenerator
    private UUID uuid;
    @NotBlank
    @Schema(description = "Nome do aluno", example = "Bernardo Schütz Alves")
    private String nome;
    @Size(min = 8, max = 8)
    @Schema(description = "Matricula do aluno", example = "12209345")
    private String matricula;
    @Email
    @Schema(description = "Email do aluno", example = "bernardo.alves@gmail.com")
    private String email;
    @NotNull
    @Embedded
    private Endereco endereco;

    @Schema(description = "Turmas vinculadas ao aluno")
    @ManyToMany
    @JoinTable(
            name = "turma_aluno",
            joinColumns = @JoinColumn(name = "id_aluno"),
            inverseJoinColumns = @JoinColumn(name = "id_turma")
    )
    @JsonIgnoreProperties("alunos")
    private List<Turma> turmas;
}

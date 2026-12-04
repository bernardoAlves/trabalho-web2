package com.example.colegio.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "turma")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Entidade de turma")
public class Turma {
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTurma;
    @UuidGenerator
    private UUID uuid;

    @Schema(description = "Código interno da turma", example = "ABCD-10")
    @NotBlank
    @Size(min = 3, max = 10)
    private String codigoTurma;

    @Schema(description = "Disciplina vinculada à turma")
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "id_disciplina")
    @JsonIgnoreProperties("turmas")
    private Disciplina disciplina;

    @Schema(description = "Alunos vinculados à turma")
    @ManyToMany
    @JoinTable(
            name = "turma_aluno",
            joinColumns = @JoinColumn(name = "id_turma"),
            inverseJoinColumns = @JoinColumn(name = "id_aluno")
    )
    @JsonIgnoreProperties("turmas")
    private List<Aluno> alunos;
}

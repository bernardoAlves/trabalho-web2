package com.example.colegio.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "disciplina")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(name = "Entidade de disciplina")
public class Disciplina {
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDisciplina;
    @UuidGenerator
    private UUID uuid;
    @NotBlank
    @Schema(description = "Nome da disciplina", example = "Matemática")
    private String nome;
    @NotBlank
    @Schema(description = "Descrição breve da disciplina", example = "Operações aritméticas e ...")
    private String descricao;
    @NotBlank
    @Schema(description = "Área do conhecimento vinculada", example = "Ciências Exatas")
    private String areaConhecimento;
    @OneToMany(mappedBy = "disciplina", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    @JsonIgnoreProperties("disciplina")
    private List<Turma> turmas;
}
